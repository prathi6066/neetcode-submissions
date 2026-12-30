class Solution {
    fun checkInclusion(s1: String, s2: String): Boolean {
        val size = s1.length
        if (size > s2.length) return false

        val target = IntArray(26)
        val current = IntArray(26)

        for (i in s1.indices) {
            target[s1[i] - 'a']++
            current[s2[i] - 'a']++
        }

        var matches = target.indices.count { target[it] == current[it] }

        fun update(index: Int, change: Int) {
            if (current[index] == target[index]) matches--
            current[index] += change
            if (current[index] == target[index]) matches++
        }

        if (matches == 26) return true

        for (end in size until s2.length) {
            update(s2[end - size] - 'a', -1)
            update(s2[end] - 'a', 1)
            if (matches == 26) return true
        }

        return false
    }
}
