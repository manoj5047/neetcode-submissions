class Solution {
    fun isPalindrome(s: String): Boolean {
        // charAt is not available in kotlin we should use [] or getOrNull(index)
        // facing issue on syntac calrification on .. in for loop
        // how to handle the middle single cahr
        // how to ignore the special chars
        // do not know that trim().replace(" ","") returns a new string instead of inplace. assumed would be inplace. 
        val cs = s.trim().replace(Regex("[^A-Za-z0-9]"),"").lowercase()
        var result = true
        for( i in 0 .. ((cs.length-1)/2))
        {
            result = result &&( (cs.getOrNull(i)?:"").equals( (cs.getOrNull((cs.length-1)-i)?:"")))
        }
        return result
    }
}
