class Solution {
    fun maxSlidingWindow(nums: IntArray, k: Int): IntArray {
        val deque = ArrayDeque<Int>()
        val result = mutableListOf<Int>()
        for(i in nums.indices) {
            if(!deque.isEmpty() && deque.first() <= i - k) {
                deque.removeFirst()
            }
            
            while(!deque.isEmpty() && nums[deque.last()] <= nums[i]) {
                deque.removeLast()
            }
            deque.addLast(i)

            if (i >= k-1) {
                result.add(nums[deque.first()])
            }
            
        }
        return result.toIntArray()
        
    }
}
