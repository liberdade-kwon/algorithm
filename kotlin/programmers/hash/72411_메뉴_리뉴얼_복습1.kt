package programmers.p72411_r1

import programmers.check
import programmers.summary

/*
 * 72411 메뉴 리뉴얼 (프로그래머스)
 * https://school.programmers.co.kr/learn/courses/30/lessons/72411
 *
 * 문제 요약
 * - 손님들이 주문한 단품메뉴 조합(orders)과 코스요리를 구성할 메뉴 개수 목록(course)이 주어진다.
 * - 각 개수마다 2명 이상의 손님이 함께 주문한 조합 중 가장 많이 주문된 조합을 코스요리로 정한다.
 * - 최다 주문 조합이 여럿이면 모두 포함하고, 결과는 사전 순으로 정렬해 돌려준다.
 *
 * 제한 사항
 * - orders의 크기: 2 이상 20 이하
 * - orders의 각 원소: 길이 2 이상 10 이하, 알파벳 대문자로만 구성, 중복 알파벳 없음
 * - course의 크기: 1 이상 10 이하
 * - course의 각 원소: 2 이상 10 이하 자연수, 오름차순, 중복 없음
 * - 반환 배열의 각 문자열도 알파벳 오름차순으로 정렬해야 한다.
 * - 반환 배열의 길이는 1 이상이 되도록 입력이 주어진다.
 *
 * 제출할 때는 class Solution 부분만 복사한다.
 */

class Solution {
    fun solution(orders: Array<String>, course: IntArray): Array<String> {
        val answer = mutableListOf<String>()
        val sorted = orders.map { it.toList().sorted().joinToString("") }

        for (n in course) {
            val combo = mutableListOf<String>()
            for (order in sorted) {
                combo.addAll(combinations(order, n))
            }
            val orderCount = combo.groupingBy { it }.eachCount()
            val max = orderCount.values.maxOrNull() ?: continue

            orderCount.entries.forEach { entry ->
                if (entry.value >= 2 && entry.value == max) {
                    answer.add(entry.key)
                }
            }
        }

        return answer.sorted().toTypedArray()
    }

    private fun combinations(order: String, n: Int, start: Int = 0, current: String = ""): List<String> {
        if (current.length == n) return listOf(current)

        val result = mutableListOf<String>()
        for (i in start until order.length) {
            result.addAll(combinations(order, n, i + 1, current + order[i]))
        }
        return result
    }
}

// main 옆 초록 실행 버튼 → 입출력 예를 기대값과 비교
fun main() {
    check(1, arrayOf("AC", "ACDE", "BCFG", "CDE")) { Solution().solution(arrayOf("ABCFG", "AC", "CDE", "ACDE", "BCFG", "ACDEH"), intArrayOf(2, 3, 4)) }
    check(2, arrayOf("ACD", "AD", "ADE", "CD", "XYZ")) { Solution().solution(arrayOf("ABCDE", "AB", "CD", "ADE", "XYZ", "XYZ", "ACD"), intArrayOf(2, 3, 5)) }
    check(3, arrayOf("WX", "XY")) { Solution().solution(arrayOf("XYZ", "XWY", "WXA"), intArrayOf(2, 3, 4)) }
    summary()
}
