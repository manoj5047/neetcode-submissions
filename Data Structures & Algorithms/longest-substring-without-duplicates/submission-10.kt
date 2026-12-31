class Solution {
    fun lengthOfLongestSubstring(s: String): Int {
        // we need to find longest substring of the given string with no repeatable characters
        //we need to store the longest substring as returnable and start index from where substring started.
        // intially it will be empty and startIndex is zero and current index is also starts from zero and will be under loop till current index becomes the last index
        // when we go through by char will check against existing result string chars if contins
        // if it contains then existing result length will become the new search point from the duplicate index 

        // var result = s[0].toString()
        // var current = 0
        // var left = current + 1
        // while(left!=s.length-1){
        //    if(s[left] == s[current]){
        //     current++
        //     result =  result.drop(1)
        //    }else{
        //     result += s[left]
        //    }
        //    left++
        // }
        // return result.length
        // we need to have two pointers on string to act as looking windos for finding longest substring
        // when we iterate everytime we find new value we add to hasset and record itslength
        // when we find duplicate value we remove value in hasset upto duplicate value in input string and record length only if its greater than previous
        // not finding duplicate will increase the windows length
        // finding duplicate will shrink the window length
        // we will do this task till window reaches it's end and converges to same index
        var window = hashSetOf<Char>()
        var length = 0
        var left = 0
        var right = 0
        while(right <= s.length - 1){
            while(window.contains(s[right])){
                window.remove(s[left])
                left++
            }
            window.add(s[right])
            right++
            if(window.size > length){
                length = window.size
            }

        }
        return length
    }
}
