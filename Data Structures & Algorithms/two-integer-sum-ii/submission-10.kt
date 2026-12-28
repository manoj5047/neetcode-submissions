class Solution {
    fun twoSum(numbers: IntArray, target: Int): IntArray {
        // input is sorted and has only valid solution
        // reduce the input size by finding compliment index could not move forward
        // have put wrong submission as I misread 1indexed array and returned direct values
        // for one of the test case time limit exceeded even though test case returned correctly.

        val result = IntArray(2)
        var left =0
        var right = numbers.size - 1
        while (left < right){
            val sum = numbers[left]+numbers[right]
            when {
                sum == target -> return intArrayOf(left +1 , right+1)
                sum < target -> left ++
                else -> right --
            }
        }
        return result
    }
}
