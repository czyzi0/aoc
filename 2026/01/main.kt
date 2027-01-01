import java.nio.file.Path
import kotlin.io.path.Path
import kotlin.io.path.name
import kotlin.io.path.readLines


val SOLUTIONS_PART1: Map<String, Int> = mapOf(
    "sample1.txt" to 186276,
    "input.txt" to 64195560,
)

val SOLUTIONS_PART2: Map<String, Int> = mapOf(
    "sample1.txt" to 193050,
    "input.txt" to 294123312,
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
    val numbers: List<Int> = filePath.readLines().map { it.toInt() }
    val counts: Map<Int, Int> = numbers.groupingBy {it}.eachCount()
    val top3 = counts.entries.sortedByDescending { it.value }.take(3)
    return top3.map { it.key }.reduce { a, b -> a * b }
}


fun solvePart2(filePath: Path): Int {
    val numbers: List<Int> = filePath.readLines().map { it.toInt() }
    val counts: Map<Int, Int> = numbers.groupingBy {it}.eachCount()
    val bottom3 = counts.entries.sortedBy { it.value }.take(3)
    return bottom3.map { it.key } .reduce { a, b -> a * b }
}


fun main(args: Array<String>) {
    args.map(::Path).forEach(::solve)
}
