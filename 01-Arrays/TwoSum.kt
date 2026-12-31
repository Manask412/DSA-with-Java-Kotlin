// LeetCode 1: Two Sum | Time O(n), Space O(n)
class Solution {
    fun twoSum(nums: IntArray, target: Int): IntArray {
        val seen = HashMap<Int, Int>() // value -> index
        for ((i, x) in nums.withIndex()) {
            val j = seen[target - x]
            if (j != null) return intArrayOf(j, i)
            seen[x] = i
        }
        return intArrayOf()
    }
}
