import java.nio.file.Path
import kotlin.io.path.Path
import kotlin.io.path.name
import kotlin.io.path.readLines


val SOLUTIONS_PART1: Map<String, Int> = mapOf(
    "sample01.txt" to 1,
    "sample02.txt" to 1,
    "sample03.txt" to 1,
    "sample04.txt" to 1,
    "sample05.txt" to 2,
    "sample06.txt" to 2,
    "sample07.txt" to 2,
    "sample08.txt" to 2,
    "sample09.txt" to 5,
    "sample10.txt" to 30,
    "input.txt" to 275,
)


fun solve(filePath: Path) {
    println("### ${filePath.name} ###")

    SOLUTIONS_PART1[filePath.name]?.let {
        val solution = solvePart1(filePath)
        println("Part 1: $solution")
        check(solution == it)
    }
}


fun solvePart1(filePath: Path): Int {
    val map: List<List<Char>> = filePath.readLines().map { it.toList() }

    val size: Int = map.size
    check(size == map[0].size)

    fun isSquare(y: Int, x: Int, s: Int): Boolean =
        map[y][x] == '#' && map[y][x + s] == '#' &&
        map[y + s][x] == '#' && map[y + s][x + s] == '#'

    var result = 0
    for (y in 0..<size - 1) {
        for (x in 0..<size - 1) {
            for (s in 1..<minOf(size - x, size - y)) {
                if (isSquare(y, x, s)) result += 1
            }
        }
    }
    return result
}


fun main(args: Array<String>) {
    args.map(::Path).forEach(::solve)
}
