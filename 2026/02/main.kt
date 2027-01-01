import java.nio.file.Path
import kotlin.io.path.Path
import kotlin.io.path.name
import kotlin.io.path.readText


val SOLUTIONS_PART1: Map<String, Int> = mapOf(
    "sample1.txt" to 16,
    "sample2.txt" to 11,
    "sample3.txt" to 30,
    "sample4.txt" to 35,
    "input.txt" to 3604,
)

val SOLUTIONS_PART2: Map<String, Int> = mapOf(
    "sample5.txt" to 32,
    "sample6.txt" to 33,
    "sample7.txt" to 55,
    "sample8.txt" to 103,
    "input.txt" to 5965,
)


fun solve(filePath: Path) {
    println("### ${filePath.name} ###")

    SOLUTIONS_PART1[filePath.name]?.let {
        val solution = solvePart1(filePath)
        println("Part 1: $solution")
        check(solution == it)
    }

    SOLUTIONS_PART2[filePath.name]?.let {
        val solution = solvePart2(filePath)
        println("Part 2: $solution")
        check(solution == it)
    }
}


fun solvePart1(filePath: Path): Int {
    return runProgram(filePath.readText().trim())
}


fun solvePart2(filePath: Path): Int {
    return runProgram(filePath
        .readText()
        .trim()
        .toList().sortedBy { "rvbgyo".indexOf(it) }
        .joinToString("")
    )
}


fun runProgram(program: String): Int {
    var x: Int = 0
    var result: Int = 0
    for (c in program) {
        val i = "roygbv".indexOf(c)
        result += i - x
        if (i <= x) result += 6
        x = i
    }
    return result
}


fun main(args: Array<String>) {
    args.map(::Path).forEach(::solve)
}
