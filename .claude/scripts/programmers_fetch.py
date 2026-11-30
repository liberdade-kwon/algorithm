#!/usr/bin/env python3
"""프로그래머스 문제 페이지(로그인 없이 보이는 범위)를 읽어 /문제 명령에 필요한 정보를 출력한다.

사용: python3 programmers_fetch.py <문제 링크 또는 번호>
출력: 번호, 제목, 본문·제한사항 텍스트, 입출력 예 표(행 단위), Kotlin 기본 코드
"""
import html
import re
import sys
import urllib.error
import urllib.request


def main():
    arg = sys.argv[1] if len(sys.argv) > 1 else ""
    m = re.search(r"lessons/(\d+)", arg) or re.fullmatch(r"(\d+)", arg.strip())
    if not m:
        print(f"에러: 문제 번호를 찾지 못함 (입력: {arg!r})")
        return 1
    num = m.group(1)
    url = f"https://school.programmers.co.kr/learn/courses/30/lessons/{num}?language=kotlin"
    req = urllib.request.Request(url, headers={"User-Agent": "Mozilla/5.0"})
    try:
        page = urllib.request.urlopen(req, timeout=20).read().decode("utf-8")
    except urllib.error.HTTPError as e:
        print(f"에러: HTTP {e.code} {e.reason} ({url})")
        return 1
    except Exception as e:  # 네트워크 에러 원문을 그대로 보여 준다
        print(f"에러: {type(e).__name__}: {e} ({url})")
        return 1

    title = re.search(r"<title>(.*?)</title>", page, re.S)
    title = html.unescape(title.group(1)).strip() if title else ""
    title = re.sub(r"^코딩테스트 연습 - ", "", title).split(" | ")[0].strip()

    desc = re.search(r'<div class="guide-section-description">(.*?)<div class="run-section"', page, re.S)
    body = desc.group(1) if desc else page
    # 표는 행 단위로 '|' 구분해서 보이게
    body = re.sub(r"</t[dh]>\s*", " | ", body)
    body = re.sub(r"</tr>", "\n", body)
    body = re.sub(r"<br\s*/?>|</p>|</li>|</h\d>", "\n", body)
    text = html.unescape(re.sub(r"<[^>]+>", "", body))
    text = re.sub(r"[ \t]+", " ", text)
    text = re.sub(r"\n\s*\n+", "\n", text).strip()
    cut = text.find("solution.kt")
    if cut > 0:
        text = text[:cut].strip()

    tpl = re.search(r'data-language="kotlin"[^>]*value="(.*?)"', page, re.S) or \
          re.search(r'value="(class Solution.*?)"', page, re.S)
    template = html.unescape(tpl.group(1)) if tpl else "(Kotlin 기본 코드를 찾지 못함)"

    if not title or "class Solution" not in template:
        print("경고: 페이지 구조가 예상과 다름. 로그인이 필요한 문제이거나 페이지가 바뀌었을 수 있음.")
    print(f"번호: {num}\n제목: {title}\n링크: https://school.programmers.co.kr/learn/courses/30/lessons/{num}")
    print("\n=== 본문 ===\n" + text)
    print("\n=== Kotlin 기본 코드 ===\n" + template)
    return 0


if __name__ == "__main__":
    sys.exit(main())
