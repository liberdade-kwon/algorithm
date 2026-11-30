fun main() {

	val s = Solution()
	println(s.solution("110010101001"))
	println(s.solution("01110"))
}


class Solution {
	fun solution(s: String): IntArray {
		var exeCnt = 0
		var zeroCnt = 0

		var str = s
		while (str != "1") {
			exeCnt += 1

			zeroCnt += str.count { it == '0' }
			str = str.replace("0", "").length.toString(2)
		}

		return intArrayOf(exeCnt, zeroCnt)
	}
}