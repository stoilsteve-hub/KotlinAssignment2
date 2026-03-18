// Advent of Code 2021 - Day 1 (1 December)
// Puzzle: Sonar Sweep
package AoC.AoC2021.Day1

import java.io.File

fun main() {
    // read the input file line by line and convert each number from text to Int
    val data = File("src/AoC/AoC2021/Day1/input.txt").readLines()
    if (data.isEmpty()) {
        println("Please paste your puzzle input into src/AoC/AoC2021/Day1/input.txt")
        return
    }

    val depths = data.map { it.toInt() }

    // Part A: I use zipWithNext() to pair each number with the one after it,
    // then count pairs where the second number is bigger than the first
    val partA = depths.zipWithNext().count { (a, b) -> b > a }
    println("Part A solution: $partA")

    // Part B: windowed(3) gives me every group of 3 consecutive numbers,
    // I sum each group, then use the same zipWithNext to count increases
    val partB = depths.windowed(3).map { it.sum() }.zipWithNext().count { (a, b) -> b > a }
    println("Part B solution: $partB")
}
