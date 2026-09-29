class Solution {
    fun search(nums: IntArray, target: Int): Int {
        var left = 0
        var right = nums.size - 1

        while(left < right) {
            var mid = left + (right - left) / 2

            if (nums[mid] > nums[right]) {
                left = mid + 1
            } else {
                right = mid
            }
        }

        val pivot = left
        left = 0
        right = nums.size - 1
        if (target >= nums[pivot] && target <= nums[right]) {
            left = pivot
        } else {
            right = pivot - 1
        }

        while(left <= right) {
            val mid = left + (right - left) / 2
            if (target > nums[mid]) {
                left = mid + 1
            } else if (target < nums[mid]) {
                right = mid - 1
            } else {
                return mid
            }
        }

        return -1

    }
}
