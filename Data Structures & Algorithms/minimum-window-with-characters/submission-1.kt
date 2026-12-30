class Solution {
    fun minWindow(s: String, t: String): String {
        if (t.isEmpty() || s.length < t.length) return ""

        val tCount = IntArray(128)
        val cCount = IntArray(128)

        for (i in t.indices) {
            tCount[t[i].code]++
            cCount[s[i].code]++
        }

        var matches = tCount.indices.count { cCount[it] >= tCount[it] }
        var start = 0
        var bestStart = 0
        var bestStrLen = Int.MAX_VALUE

        if (matches == tCount.size) {
            return s.substring(0, t.length)
        }

        for (end in t.length until s.length) {
            val incoming = s[end].code
            cCount[incoming]++
            if (cCount[incoming] == tCount[incoming]) {
                matches++
            }

            while (matches == tCount.size) {
                val length = end - start + 1
                if (length < bestStrLen) {
                    bestStart = start
                    bestStrLen = length
                }

                val outgoing = s[start].code
                if (cCount[outgoing] == tCount[outgoing]) {
                    matches--
                }
                cCount[outgoing]--
                start++
            }
        }

        if (bestStrLen == Int.MAX_VALUE) return ""
        return s.substring(bestStart, bestStart + bestStrLen)
    }
}
