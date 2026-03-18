// Advent of Code 2021 - Day 2 (2 December)
// Puzzle: Dive!
package AoC.AoC2021.Day2

import java.io.File

fun main() {
    val data = File("src/AoC/AoC2021/Day2/input.txt").readLines()
    if (data.isEmpty()) {
        println("Please paste your puzzle input into src/AoC/AoC2021/Day2/input.txt")
        return
    }

    // Part A - each command moves the submarine in a simple way
    // forward increases horizontal, down increases depth, up decreases it
    var horizontalA = 0
    var depthA = 0
    for (line in data) {
        val parts = line.split(" ") // splits "forward 5" into ["forward", "5"]
        val command = parts[0]
        val value = parts[1].toInt()
        when (command) {
            "forward" -> horizontalA += value
            "down"    -> depthA += value
            "up"      -> depthA -= value
        }
    }
    println("Part A solution: ${horizontalA * depthA}")

    // Part B - now "down" and "up" change the aim, not depth directly
    // depth only changes when we go forward, and by aim * value
    var horizontalB = 0
    var depthB = 0
    var aim = 0
    for (line in data) {
        val parts = line.split(" ")
        val command = parts[0]
        val value = parts[1].toInt()
        when (command) {
            "down"    -> aim += value
            "up"      -> aim -= value
            "forward" -> {
                horizontalB += value
                depthB += aim * value // depth increases based on current aim times how far we move
            }
        }
    }
    println("Part B solution: ${horizontalB * depthB}")
}
