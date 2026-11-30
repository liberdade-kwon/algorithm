package programmers

// 프로그래머스 풀이 파일의 main()에서 입출력 예를 확인하는 도우미. 수정하지 않아도 된다.

private var total = 0
private var passed = 0

private fun show(v: Any?): String = arrayOf<Any?>(v).contentDeepToString().removeSurrounding("[", "]")

fun <T> check(no: Int, expected: T, run: () -> T) {
    total++
    val start = System.nanoTime()
    val result = runCatching(run)
    val ms = (System.nanoTime() - start) / 1_000_000
    val actual = result.getOrElse { e ->
        if (e is NotImplementedError) println("예제 $no: ❌ 아직 풀이 없음 (TODO)")
        else println("예제 $no: ❌ 에러 ${ms}ms  ${e::class.simpleName}: ${e.message}")
        return
    }
    if (arrayOf<Any?>(expected).contentDeepEquals(arrayOf<Any?>(actual))) {
        passed++
        println("예제 $no: ✅ ${ms}ms  결과 ${show(actual)}")
    } else {
        println("예제 $no: ❌ ${ms}ms  기대 ${show(expected)}  /  결과 ${show(actual)}")
    }
}

fun summary() = println("── ${total}개 중 ${passed}개 통과")
