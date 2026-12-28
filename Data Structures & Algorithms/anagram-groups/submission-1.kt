class Solution {
    fun groupAnagrams(strs: Array<String>): List<List<String>> {
        // first idea is to take a map of  <Int, List<String>>
        // iterate over the input
        // for each word calculate it's character sum use it as key
        // when next word comes in iteration check keys has same character summation
        // if yes add to the values list if no add to a new entry
        // end return the map values as a list
        // asciisum failed at  23rd test case for duh and ill(first submit at 8:30)
        // need to change appraoch
        val gMap = mutableMapOf<String,MutableList<String>>()
        for (str in strs){
            // looked up syntax in other page
            val asciiSum = str.toCharArray().apply{sort()}.concatToString()
            if(gMap.contains(asciiSum)){
                gMap[asciiSum]!!.add(str)
            } else {
                gMap[asciiSum] = mutableListOf(str)
                }
        }
        return gMap.values.toList()

    }
}
