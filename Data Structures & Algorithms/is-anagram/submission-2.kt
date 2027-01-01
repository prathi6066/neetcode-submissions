class Solution {
    fun isAnagram(s: String, t: String): Boolean {
        val tMap = mutableMapOf<Char, Int>()

        for (c in t) {
            tMap[c] = tMap.getOrDefault(c, 0) + 1
        }

        for (c in s) {
            val count = tMap[c] ?: return false
            if (count == 1) {
                tMap.remove(c)
            } else {
                tMap[c] = count - 1
            }
        }

        return tMap.isEmpty()
    }
    
}
