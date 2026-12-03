package programmers.p86491

import programmers.check
import programmers.summary

/*
 * 86491 최소직사각형 (프로그래머스, 완전탐색)
 * https://school.programmers.co.kr/learn/courses/30/lessons/86491
 *
 * 문제 요약
 * - 명함마다 가로·세로 길이가 주어지며, 명함은 눕혀서(회전해서) 수납할 수 있다.
 * - 모든 명함을 넣을 수 있는 가장 작은 지갑의 크기(가로 x 세로)를 돌려준다.
 *
 * 제한 사항
 * - sizes의 길이: 1 이상 10,000 이하
 * - sizes의 원소는 [w, h] 형식 (w: 가로 길이, h: 세로 길이)
 * - w, h: 1 이상 1,000 이하 자연수
 *
 * 제출할 때는 class Solution 부분만 복사한다.
 */

class Solution {
    fun solution(sizes: Array<IntArray>): Int {
        var width = 0
        val heights = mutableListOf<Int>()

        for (size in sizes) {
            var max = 0
            if (size[0] > size[1]) {
                heights.add(size[1])
                max = size[0]
            } else {
                heights.add(size[0])
                max = size[1]
            }

            if (width < max) width = max
        }

        return width.times(heights.max())
    }
}

// main 옆 초록 실행 버튼 → 입출력 예를 기대값과 비교
fun main() {
    check(1, 4000) { Solution().solution(arrayOf(intArrayOf(60, 50), intArrayOf(30, 70), intArrayOf(60, 30), intArrayOf(80, 40))) }
    check(2, 120) { Solution().solution(arrayOf(intArrayOf(10, 7), intArrayOf(12, 3), intArrayOf(8, 15), intArrayOf(14, 7), intArrayOf(5, 15))) }
    check(3, 133) { Solution().solution(arrayOf(intArrayOf(14, 4), intArrayOf(19, 6), intArrayOf(6, 16), intArrayOf(18, 7), intArrayOf(7, 11))) }
    summary()
}
