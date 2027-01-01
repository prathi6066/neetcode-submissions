class Solution {
    fun twoSum(nums: IntArray, target: Int): IntArray {
        val tMap = mutableMapOf<Int, Int>()

        for (i in nums.indices) {
            val needed = target - nums[i]
            val previousIndex = tMap[needed]

            if (previousIndex != null) {
                return intArrayOf(previousIndex, i)
            }

            tMap[nums[i]] = i
        }

        return intArrayOf()
    }
}
