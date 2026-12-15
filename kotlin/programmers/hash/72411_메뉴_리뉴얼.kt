package programmers.p72411

import programmers.check
import programmers.summary

/*
 * 72411 메뉴 리뉴얼 (프로그래머스)
 * https://school.programmers.co.kr/learn/courses/30/lessons/72411
 *
 * 문제 요약
 * - 손님들이 주문한 단품메뉴 문자열 목록 orders와, 만들고 싶은 코스요리의 메뉴 개수 목록 course가 주어진다.
 * - 코스요리는 2개 이상의 단품메뉴로 이루어지며, 최소 2명 이상의 손님이 함께 주문한 조합만 후보가 된다.
 * - course의 각 개수마다 가장 많이 함께 주문된 조합(동률이면 모두)을 골라,
 *   각 조합을 알파벳순 문자열로 만들어 사전 순으로 정렬한 배열을 돌려준다.
 *
 * 제한 사항
 * - orders의 크기: 2 이상 20 이하
 * - orders의 각 원소: 길이 2 이상 10 이하, 알파벳 대문자로만 구성, 한 문자열 안에 같은 알파벳 중복 없음
 * - course의 크기: 1 이상 10 이하
 * - course의 각 원소: 2 이상 10 이하 자연수, 오름차순 정렬, 중복 없음
 * - 반환 배열의 길이가 1 이상이 되도록 입력이 주어진다.
 *
 * 제출할 때는 class Solution 부분만 복사한다.
 */

class Solution {
    fun solution(orders: Array<String>, course: IntArray): Array<String> {
        val sorted = orders.map { it.toList().sorted().joinToString("") }
        val answer = mutableListOf<String>()

        for (n in course) {
            val count = mutableMapOf<String, Int>()
            for (order in sorted) {
                pick(order, n, 0, "", count)
            }
            val max = count.values.maxOrNull() ?: continue
            if (max < 2) continue
            for ((combo, cnt) in count) {
                if (cnt == max) answer.add(combo)
            }
        }
        return answer.sorted().toTypedArray()
    }

    private fun pick(order: String, n: Int, start: Int, current: String, count: MutableMap<String, Int>) {
        if (current.length == n) {
            count[current] = (count[current] ?: 0) + 1
            return
        }
        for (i in start until order.length) {
            pick(order, n, i + 1, current + order[i], count)
        }
    }
}

// main 옆 초록 실행 버튼 → 입출력 예를 기대값과 비교
fun main() {
    check(1, arrayOf("AC", "ACDE", "BCFG", "CDE")) { Solution().solution(arrayOf("ABCFG", "AC", "CDE", "ACDE", "BCFG", "ACDEH"), intArrayOf(2, 3, 4)) }
    check(2, arrayOf("ACD", "AD", "ADE", "CD", "XYZ")) { Solution().solution(arrayOf("ABCDE", "AB", "CD", "ADE", "XYZ", "XYZ", "ACD"), intArrayOf(2, 3, 5)) }
    check(3, arrayOf("WX", "XY")) { Solution().solution(arrayOf("XYZ", "XWY", "WXA"), intArrayOf(2, 3, 4)) }
    summary()
}
