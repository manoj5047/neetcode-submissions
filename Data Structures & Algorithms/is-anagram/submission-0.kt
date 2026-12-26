class Solution {
    fun isAnagram(s: String, t: String): Boolean {
        // first thought unable to remeber array syntax
        if (s.length != t.length) return false
        // first error, not able to remeber int array syntax
        val countArray = IntArray(32)
        
        // could not run first time due to writing wrong logic where I was  doing for(i in sArray){
        //     countArray[i-'a']++
        //     countArray[i-'a']--
        // }
      // optimisation after seeing submit successfully. I was creating seperate tochararrays for both s and t and usintg them inside for loop. instead can direct access the indices with [].
        for(i in s.indices){
            countArray[s[i] - 'a']++
            countArray[t[i] - 'a']--
        }
        // sum syntax not able to remeber.
          // second time unable to run due to using sum at end like countArray.sum()==0
        return (countArray.all{it==0})

    }
}
