class Solution {
    fun hasDuplicate(nums: IntArray): Boolean {
val returnset = mutableSetOf<Int>()
for(num in nums){
    if(! returnset.add(num)){
        return true
    }
}
return  false
    }
}

