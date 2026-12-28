class Solution {
    fun twoSum(nums: IntArray, target: Int): IntArray {
        // This is the second iteration of code after unable to find solution
        // major logical issues are searching the compliment instead of current iteration number
        // also storing index at key and compliment at value
        // struggled very badly with syntax
        // took hints from gpt and wrote from memory.
        val cMap = mutableMapOf<Int,Int>()
        val result = IntArray(2)
        for((index,number) in nums.withIndex()){
            if(cMap.keys.contains(number)){
                result[0]=(cMap[number]?:0)
                result[1]=(index)
                return result
            }else{
                cMap[target-number] = index
            }
        }
        return result
}
}
