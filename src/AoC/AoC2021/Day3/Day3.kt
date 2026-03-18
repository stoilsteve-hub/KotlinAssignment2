// Advent of Code 2021 - Day 3 (3 December)
// Puzzle: Binary Diagnostic
package AoC.AoC2021.Day3

import java.io.File

fun main() {
    val data = File("src/AoC/AoC2021/Day3/input.txt").readLines()
    if (data.isEmpty()) {
        println("Please paste your puzzle input into src/AoC/AoC2021/Day3/input.txt")
        return
    }

    val numBits = data[0].length // all numbers have the same length, so I just check the first

    // Part A - build the gamma and epsilon rates bit by bit
    // gamma takes the most common bit at each position, epsilon takes the opposite
    var gammaStr = ""
    var epsilonStr = ""
    for (col in 0 until numBits) {
        val ones = data.count { it[col] == '1' }
        val zeroes = data.size - ones
        if (ones > zeroes) {
            gammaStr += "1"
            epsilonStr += "0"
        } else {
            gammaStr += "0"
            epsilonStr += "1"
        }
    }
    // toInt(2) converts a binary string like "10110" into a normal decimal number
    val gamma = gammaStr.toInt(2)
    val epsilon = epsilonStr.toInt(2)
    println("Part A solution: ${gamma * epsilon}")

    // Part B - filter the list down to one number by looking at one bit at a time
    // isOxygen=true keeps the most common bit, isOxygen=false keeps the least common bit
    fun filterData(list: List<String>, isOxygen: Boolean, col: Int = 0): String {
        if (list.size == 1) return list[0] // base case: only one number left, that's the answer
        val ones = list.count { it[col] == '1' }
        val zeroes = list.size - ones
        val keepBit = if (isOxygen) {
            if (ones >= zeroes) '1' else '0' // oxygen: keep most common, 1 wins ties
        } else {
            if (ones >= zeroes) '0' else '1' // CO2: keep least common, 0 wins ties
        }
        val filtered = list.filter { it[col] == keepBit }
        return filterData(filtered, isOxygen, col + 1) // recurse with next bit position
    }

    val oxygen = filterData(data, true).toInt(2)
    val co2 = filterData(data, false).toInt(2)
    println("Part B solution: ${oxygen * co2}")
}
