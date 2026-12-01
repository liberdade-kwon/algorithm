package programmers.p138476

import programmers.check
import programmers.summary

/*
 * 138476 귤 고르기 (프로그래머스, 해시)
 * https://school.programmers.co.kr/learn/courses/30/lessons/138476
 *
 * 문제 요약
 * - 귤 크기가 담긴 배열 tangerine에서 k개를 골라 상자 하나에 담는다.
 * - 담은 귤의 크기 종류 수를 최소로 만들 때, 그 최솟값을 돌려준다.
 *
 * 제한 사항
 * - 1 ≤ k ≤ tangerine의 길이 ≤ 100,000
 * - 1 ≤ tangerine의 원소 ≤ 10,000,000
 *
 * 제출할 때는 class Solution 부분만 복사한다.
 */

class Solution {
    fun solution(k: Int, tangerine: IntArray): Int {
        val group = tangerine.groupBy { it }.entries.sortedByDescending { it.value.size }
        val kind = mutableListOf<Int>()
        var cnt = k
        for (entry in group) {
            cnt -= entry.value.size
            kind.add(entry.key)

            if (cnt <= 0) return kind.size
        }
        return -1
    }
}

// main 옆 초록 실행 버튼 → 입출력 예를 기대값과 비교
fun main() {
    check(1, 3) { Solution().solution(6, intArrayOf(1, 3, 2, 5, 4, 5, 2, 3)) }
    check(2, 2) { Solution().solution(4, intArrayOf(1, 3, 2, 5, 4, 5, 2, 3)) }
    check(3, 1) { Solution().solution(2, intArrayOf(1, 1, 1, 1, 2, 2, 2, 3)) }
    summary()
}
