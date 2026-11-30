package programmers.p1845

import programmers.check
import programmers.summary

/*
 * 1845 폰켓몬 (프로그래머스, 해시)
 * https://school.programmers.co.kr/learn/courses/30/lessons/1845
 *
 * 문제 요약
 * - 연구실에 있는 N마리의 폰켓몬 중 N/2마리를 골라 가져갈 수 있다.
 * - 폰켓몬의 종류 번호가 담긴 배열 nums가 주어질 때, N/2마리를 고르면서 가질 수 있는 폰켓몬 종류 수의 최댓값을 돌려준다.
 *
 * 제한 사항
 * - nums의 길이 N: 1 이상 10,000 이하의 자연수, 항상 짝수
 * - 폰켓몬 종류 번호: 1 이상 200,000 이하의 자연수
 *
 * 제출할 때는 class Solution 부분만 복사한다.
 */

/**
 * 흠 어떻게 풀어야할 까
 * 뭔가 중복 수열을 사용해서 수열의 리스트들을 만들고
 * 그 중에 중복이 가장 적은 리스트의 원소 갯수를 반환하면 되지 않을까?
 */

class Solution {
    fun solution(nums: IntArray): Int {
        val kind = nums.toSet().size
        val cnt = nums.size / 2

        return minOf(kind, cnt)
    }
}

// main 옆 초록 실행 버튼 → 입출력 예를 기대값과 비교
fun main() {
    check(1, 2) { Solution().solution(intArrayOf(3, 1, 2, 3)) }
    check(2, 3) { Solution().solution(intArrayOf(3, 3, 3, 2, 2, 4)) }
    check(3, 2) { Solution().solution(intArrayOf(3, 3, 3, 2, 2, 2)) }
    summary()
}
