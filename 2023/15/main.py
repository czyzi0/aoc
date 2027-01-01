import sys
from pathlib import Path


SOLUTIONS_PART1 = {
    "sample1.txt": 1320,
    "input.txt": 512283,
}


def solve(file_path):
    print(f"### {file_path.name} ###")

    if file_path.name in SOLUTIONS_PART1:
        solution_part1_ = solve_part1(file_path)
        print(f"Part 1: {solution_part1_}")
        solution_part1 = SOLUTIONS_PART1[file_path.name]
        assert solution_part1_ == solution_part1


def solve_part1(file_path):
    with open(file_path, "r", encoding="utf-8") as f:
        return sum(lpf_hash(i) for i in f.read().strip().split(","))


def lpf_hash(text):
    result = 0
    for chr in text:
        result += ord(chr)
        result *= 17
        result %= 256
    return result


if __name__ == "__main__":
    for file_path_ in sys.argv[1:]:
        solve(Path(file_path_))
