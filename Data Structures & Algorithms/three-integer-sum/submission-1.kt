class Solution {
    fun threeSum(nums: IntArray): List<List<Int>> {
      // sort the numbers
      nums.sort()
      // get result object
      val result = mutableListOf<List<Int>>()
      // iterate with index and element
      for((index, number) in nums.withIndex()){
        // return upon number is greater than zero, becuase sum has to be zero. and since it is sorted if the value is zero means no need to continue further
        if(number > 0) continue
        // continue upon index is greater than zero to avoid -1 index check and when previous value and current value same skip the routine
        if(index > 0 && number == nums[index-1]) continue
        // start building pointers
        var currentPointer = index
        var leftPointer = index + 1
        var rightPointer = nums.lastIndex
        // when left pointer is before right pointer we will do our searching for the triplets
        while(leftPointer < rightPointer){
            // get the sum value of pointer
            val sum = nums[currentPointer] + nums [leftPointer] + nums[rightPointer]
            // check if sum ==0 , sum <0 , sum >0
            when{
                sum == 0 -> {
                    // sum ==0 we got our triplet so we will add to result list first
                    result.add(listOf(nums[currentPointer], nums[leftPointer], nums[rightPointer]))
                    // then we move our left and right pointer towards each other by one to find for any other values inbetween that may form zero in summation of triplet
                    leftPointer ++ // one step forward
                    rightPointer -- // one step backward
                    
                    // now we need to avoid the duplicate additions. we can do that by iterating the middle while checking if next value is equal to previous value move the pointer
                    while(leftPointer < rightPointer && nums[leftPointer] == nums[leftPointer-1]) leftPointer ++
                                    }
                sum < 0 -> {
                        // when sum is less than zero our left pointer needs more value to equal to zero. since sorted so we will move ahead the pointer to next
                        leftPointer++
                }
                sum >0 -> {
                    // when the sum is greater than zero our right pointer has higher value so we will search for lower value to make it equal to zero so we will move to previous value since sorted
                    rightPointer --

                }
            }
        }      
    }
        return result
    }
}
