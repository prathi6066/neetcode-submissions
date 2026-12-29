class Solution {
    fun lengthOfLongestSubstring(s: String): Int {
        val lastSeen = IntArray(256) { -1 }
        var maxLen = 0
        var start = 0
        for(end in s.indices) {
            val c = s[end]
            val previous = lastSeen[c.code]
            if (previous >= start) {
                start = previous + 1
            }
            lastSeen[c.code] = end
            maxLen=maxOf(maxLen, end- start + 1)
        }

        return maxLen
    
    
   }
}
