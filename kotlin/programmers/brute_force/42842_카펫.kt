package programmers.p42842

import programmers.check
import programmers.summary

/*
 * 42842 카펫 (프로그래머스, 완전탐색)
 * https://school.programmers.co.kr/learn/courses/30/lessons/42842
 *
 * 문제 요약
 * - 가운데는 노란 격자, 바깥 테두리 한 줄은 갈색 격자인 직사각형 카펫이 있다.
 * - 갈색 격자 수 brown, 노란 격자 수 yellow가 주어질 때 카펫의 [가로, 세로]를 돌려준다.
 *
 * 제한 사항
 * - brown: 8 이상 5,000 이하 자연수
 * - yellow: 1 이상 2,000,000 이하 자연수
 * - 가로 길이 >= 세로 길이
 *
 * 제출할 때는 class Solution 부분만 복사한다.
 */

class Solution {
    fun solution(brown: Int, yellow: Int): IntArray {
        var answer = intArrayOf()
        val total = brown + yellow

        for (h in 2 .. total) {
            if (total % h != 0 ) continue
            val w = total / h
            if (w < h) break
            if ((w - 2) * (h - 2) != yellow) continue

            answer = intArrayOf(w, h)
        }
        return answer
    }
}

// main 옆 초록 실행 버튼 → 입출력 예를 기대값과 비교
fun main() {
    check(1, intArrayOf(4, 3)) { Solution().solution(10, 2) }
    check(2, intArrayOf(3, 3)) { Solution().solution(8, 1) }
    check(3, intArrayOf(8, 6)) { Solution().solution(24, 24) }
    summary()
}
