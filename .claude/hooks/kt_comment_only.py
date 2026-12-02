#!/usr/bin/env python3
"""튜터 가드레일: .kt 파일 수정은 `//` 주석 줄을 넣거나 빼는 것만 허용한다.

수정 전 파일과 수정 후 파일에서 '주석이 아닌 줄'만 뽑아 비교한다.
둘이 같으면(주석만 바뀜) 허용, 다르면(코드가 바뀜) exit 2로 막는다.
"""
import json
import os
import re
import sys


def code_lines(text):
    lines = []
    for line in text.splitlines():
        s = line.strip()
        if s and not s.startswith("//"):
            lines.append(s)
    return lines


# /문제 명령의 새 문제 파일만 예외: programmers/ 아래 아직 없는 파일이고,
# class Solution 안에 solution 함수 하나만 있으며 그 본문이 프로그래머스 기본 코드
# (`var answer = ...` 한 줄 + `return answer`) 또는 기본 코드가 없을 때의 TODO() 뿐일 때.
SCAFFOLD_SOLUTION = re.compile(
    r"class Solution\s*\{\s*fun solution\([^)]*\)\s*(:\s*[^{=]+)?\{\s*"
    r"(TODO\(\)|va[rl] answer\b[^\n;{}]*\n\s*return answer)\s*\}\s*\}"
)


def is_new_problem_scaffold(path, content):
    if os.path.exists(path) or "/kotlin/programmers/" not in path:
        return False
    if len(re.findall(r"^\s*class Solution\b", content, re.M)) != 1:
        return False
    return SCAFFOLD_SOLUTION.search(content) is not None


def apply_edit(content, old, new, replace_all):
    if old not in content:
        return None  # Edit 도구가 스스로 실패할 상황이므로 판단하지 않는다
    return content.replace(old, new) if replace_all else content.replace(old, new, 1)


def main():
    data = json.load(sys.stdin)
    tool = data.get("tool_name", "")
    ti = data.get("tool_input", {}) or {}
    path = ti.get("file_path", "")
    if not path.endswith(".kt"):
        return 0

    before = ""
    if os.path.exists(path):
        with open(path, encoding="utf-8") as f:
            before = f.read()

    if tool == "Write":
        after = ti.get("content", "")
        if is_new_problem_scaffold(path, after):
            return 0
    elif tool == "Edit":
        after = apply_edit(before, ti.get("old_string", ""), ti.get("new_string", ""),
                           ti.get("replace_all", False))
    elif tool == "MultiEdit":
        after = before
        for e in ti.get("edits", []):
            after = apply_edit(after, e.get("old_string", ""), e.get("new_string", ""),
                               e.get("replace_all", False))
            if after is None:
                break
    else:
        return 0

    if after is None:
        return 0

    if code_lines(before) != code_lines(after):
        sys.stderr.write(
            "튜터 가드레일: .kt 파일에는 '//' 주석 줄만 넣거나 지울 수 있어. "
            "코드 줄을 추가·수정·삭제하거나 코드 줄 끝에 주석을 붙이는 건 막혀 있어. "
            "막힌 줄 바로 위에 '// 🧑‍🏫 튜터: ...' 한 줄로 따로 넣어.\n"
        )
        return 2
    return 0


if __name__ == "__main__":
    sys.exit(main())
