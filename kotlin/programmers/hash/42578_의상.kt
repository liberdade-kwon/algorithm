package programmers.p42578

import programmers.check
import programmers.summary

/*
 * 42578 의상 (프로그래머스)
 * https://school.programmers.co.kr/learn/courses/30/lessons/42578
 *
 * 문제 요약
 * - 코니가 가진 의상은 [이름, 종류]로 주어지며, 같은 종류의 의상은 한 번에 최대 1개만 입을 수 있다.
 * - 하루에 최소 한 개의 의상은 입고, 입은 의상 구성이 하나라도 다르면 서로 다른 조합으로 센다.
 * - 가능한 서로 다른 옷 조합의 수를 돌려준다.
 *
 * 제한 사항
 * - 의상의 수: 1개 이상 30개 이하
 * - clothes의 각 행은 [의상의 이름, 의상의 종류]
 * - 같은 이름을 가진 의상은 존재하지 않는다.
 * - 모든 문자열의 길이는 1 이상 20 이하, 알파벳 소문자 또는 '_'로만 이루어짐
 *
 * 제출할 때는 class Solution 부분만 복사한다.
 */

class Solution {
    fun solution(clothes: Array<Array<String>>): Int {
        return clothes.groupingBy { it[1] }.eachCount().values.fold(0) { acc, n -> acc * n + acc + n }
    }
}

// main 옆 초록 실행 버튼 → 입출력 예를 기대값과 비교
fun main() {
    check(1, 5) { Solution().solution(arrayOf(arrayOf("yellow_hat", "headgear"), arrayOf("blue_sunglasses", "eyewear"), arrayOf("green_turban", "headgear"))) }
    check(2, 3) { Solution().solution(arrayOf(arrayOf("crow_mask", "face"), arrayOf("blue_sunglasses", "face"), arrayOf("smoky_makeup", "face"))) }
    summary()
}
