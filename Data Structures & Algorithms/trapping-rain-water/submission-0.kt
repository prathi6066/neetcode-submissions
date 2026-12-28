class Solution {
    fun trap(height: IntArray): Int {
        val leftMax = IntArray(height.size)
        val rightMax = IntArray(height.size)

        var tallestLeft = 0
        var tallestRight = 0
        for (i in height.indices) {
            tallestLeft = maxOf(tallestLeft, height[i])
            leftMax[i] = tallestLeft

            val rIndex = height.lastIndex - i
            tallestRight = maxOf(tallestRight, height[rIndex])
            rightMax[rIndex] = tallestRight

        }

        var result = 0
        for (i in height.indices) {
            result += minOf(leftMax[i], rightMax[i]) - height[i]
        }

        return result
    }
}
