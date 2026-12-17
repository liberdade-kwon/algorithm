package programmers.p132265

import programmers.check
import programmers.summary

/*
 * 132265 롤케이크 자르기 (프로그래머스)
 * https://school.programmers.co.kr/learn/courses/30/lessons/132265
 *
 * 문제 요약
 * - 여러 토핑이 일렬로 올려진 롤케이크를 한 곳에서 잘라 두 조각으로 나눈다.
 * - 두 조각에 올라간 토핑의 종류 수가 서로 같으면 공평하게 나눈 것이다.
 * - 토핑 번호 배열 topping이 주어질 때, 공평하게 자르는 방법의 수를 돌려준다.
 *
 * 제한 사항
 * - topping의 길이: 1 이상 1,000,000 이하
 * - topping의 원소: 1 이상 10,000 이하
 *
 * 제출할 때는 class Solution 부분만 복사한다.
 */

class Solution {
    fun solution(topping: IntArray): Int {
        var answer: Int = 0
        val left = mutableSetOf<Int>()
        var right = topping.toList().groupingBy { it }.eachCount().keys.toSet().size

        for (i in topping.indices) {
            val eachCount = topping.slice(i until topping.size).groupingBy { it }.eachCount().toMutableMap()
            val elem = topping[i]

            if (eachCount[elem]!! - 1 <= 0) right -= 1
            if (elem !in left) left.add(elem)

            if (left.size == right)
                answer += 1
        }

        return answer
    }
}

// main 옆 초록 실행 버튼 → 입출력 예를 기대값과 비교
fun main() {
    check(1, 2) { Solution().solution(intArrayOf(1, 2, 1, 3, 1, 4, 1, 2)) }
    check(2, 0) { Solution().solution(intArrayOf(1, 2, 3, 1, 4)) }
    summary()
}
