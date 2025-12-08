package revision.permutation

import kotlin.math.abs

fun main() {
	val n = readln().toInt()
	val abilities = Array(n) { readln().split(" ").map { it.toInt() }.toIntArray() }
	val allIdx = (0 until n).toSet()

	fun solution(idx: Int, choice: List<Int>): Int {
		if (choice.size == n / 2) {
			val restTeamIdx = allIdx - choice.toSet()
			val teamA = abilities.calculateTeamAbility(choice)
			val teamB = abilities.calculateTeamAbility(restTeamIdx.toList())
			return abs(teamA - teamB)
		}

		if (idx == n) return Int.MAX_VALUE

		val result1 = solution(idx + 1, choice + idx)
		val result2 = solution(idx + 1, choice)
		return minOf(result1, result2)
	}

	solution(0, emptyList()).let(::println)
}

private fun Array<IntArray>.calculateTeamAbility(team: List<Int>): Int {
	return team.sumOf { i ->
		team.sumOf { j ->
			if (i != j) this[i][j] else 0
		}
	}
}