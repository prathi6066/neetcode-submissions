class Solution {
    fun characterReplacement(s: String, k: Int): Int {
        val cCount = IntArray(26)
        var start = 0
        var highestCount = 0    
        var bestLen = 0
        for (end in s.indices) {
            cCount[s[end]-'A']++
            highestCount=maxOf(cCount[s[end]-'A'], highestCount)
            while((end - start + 1) - highestCount > k) {
                cCount[s[start] - 'A']--
                start++
                highestCount = cCount.max()
            }
            bestLen =maxOf(bestLen, end- start + 1)
        }
        return bestLen
    }

}
