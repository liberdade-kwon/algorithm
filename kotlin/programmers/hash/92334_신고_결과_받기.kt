package programmers.p92334

import programmers.check
import programmers.summary

/*
 * 92334 신고 결과 받기 (프로그래머스)
 * https://school.programmers.co.kr/learn/courses/30/lessons/92334
 *
 * 문제 요약
 * - 각 유저는 다른 유저를 신고할 수 있고, 같은 유저가 같은 대상을 여러 번 신고해도 1회로만 센다.
 * - 신고당한 횟수가 k번 이상인 유저는 정지되며, 그 유저를 신고한 모든 유저에게 처리 결과 메일이 한 통씩 간다.
 * - id_list, report, k가 주어질 때 id_list 순서대로 각 유저가 받은 메일 수를 [배열]로 돌려준다.
 *
 * 제한 사항
 * - id_list 길이: 2 이상 1,000 이하
 * - id_list 원소 길이: 1 이상 10 이하, 알파벳 소문자, 중복 없음
 * - report 길이: 1 이상 200,000 이하
 * - report 원소 길이: 3 이상 21 이하, "이용자id 신고한id" 형태(공백 하나로 구분), 알파벳 소문자
 * - 자기 자신을 신고하는 경우는 없다.
 * - k: 1 이상 200 이하 자연수
 *
 * 제출할 때는 class Solution 부분만 복사한다.
 */

class Solution {
    fun solution(id_list: Array<String>, report: Array<String>, k: Int): IntArray {
        val reportCnt = id_list.associateWith { 0 }.toMutableMap()
        val mailCnt = id_list.associateWith { 0 }.toMutableMap()
        val distinct = report.distinct()
        distinct.forEach {
            val split = it.split(" ")
            val reported = split[1]
            reportCnt[reported] = reportCnt[reported]!!.plus(1)
        }

        for (report in distinct) {
            val split = report.split(" ")
            val reporter = split[0]
            val reported = split[1]

            if (reportCnt[reported]!! >= k) {
                mailCnt[reporter] = mailCnt[reporter]!! + 1
            }
        }

        val answer = mutableListOf<Int>()
        id_list.forEach {
            answer.add(mailCnt[it]!!)
        }

        return answer.toIntArray()
    }
}

// main 옆 초록 실행 버튼 → 입출력 예를 기대값과 비교
fun main() {
    check(1, intArrayOf(2, 1, 1, 0)) {
        Solution().solution(
            arrayOf("muzi", "frodo", "apeach", "neo"),
            arrayOf("muzi frodo", "apeach frodo", "frodo neo", "muzi neo", "apeach muzi"),
            2
        )
    }
    check(2, intArrayOf(0, 0)) {
        Solution().solution(
            arrayOf("con", "ryan"),
            arrayOf("ryan con", "ryan con", "ryan con", "ryan con"),
            3
        )
    }
    summary()
}
