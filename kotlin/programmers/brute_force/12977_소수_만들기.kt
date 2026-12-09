package programmers.p12977

import programmers.check
import programmers.summary

/*
 * 12977 소수 만들기 (프로그래머스)
 * https://school.programmers.co.kr/learn/courses/30/lessons/12977
 *
 * 문제 요약
 * - 숫자가 담긴 배열 nums에서 서로 다른 3개를 골라 더한다.
 * - 그 합이 소수가 되는 경우가 모두 몇 가지인지 구해서 돌려준다.
 *
 * 제한 사항
 * - nums의 길이: 3 이상 50 이하
 * - nums의 각 원소: 1 이상 1,000 이하의 자연수
 * - nums에는 중복된 숫자가 없다.
 *
 * 제출할 때는 class Solution 부분만 복사한다.
 */

class Solution {
    fun solution(nums: IntArray): Int {
        var answer = 0

        for (i in nums.indices) {
            for (j in i + 1 until nums.size) {
                for (k in j + 1 until nums.size) {
                    val isPrime = nums[i] + nums[j] + nums[k]
                    if (!isPrimeNumber(isPrime)) continue

                    answer += 1
                }
            }
        }
        return answer
    }

    fun isPrimeNumber(n: Int): Boolean {
        for (i in 2 until n) {
            if (n % i == 0) return false
        }

        return true
    }
}

// main 옆 초록 실행 버튼 → 입출력 예를 기대값과 비교
fun main() {
    check(1, 1) { Solution().solution(intArrayOf(1, 2, 3, 4)) }
    check(2, 4) { Solution().solution(intArrayOf(1, 2, 7, 6, 4)) }
    summary()
}
