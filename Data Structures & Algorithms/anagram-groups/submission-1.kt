class Solution {
    fun groupAnagrams(strs: Array<String>): List<List<String>> {
        val groups = mutableMapOf<String, MutableList<String>>()

        for (str in strs) {
            val sorted = String(str.toCharArray().apply { sort() })
            groups.getOrPut(sorted) { mutableListOf() }.add(str)
        }

        return groups.values.toList()
    }
}
