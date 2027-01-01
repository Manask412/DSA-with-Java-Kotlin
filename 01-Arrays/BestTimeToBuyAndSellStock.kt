// LeetCode 121: Best Time to Buy and Sell Stock | Time O(n), Space O(1)
class Solution {
    fun maxProfit(prices: IntArray): Int {
        var lowest = Int.MAX_VALUE
        var best = 0
        for (price in prices) {
            lowest = minOf(lowest, price)
            best = maxOf(best, price - lowest)
        }
        return best
    }
}
