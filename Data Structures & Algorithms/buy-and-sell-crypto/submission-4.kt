class Solution {
    fun maxProfit(prices: IntArray): Int {
       // after brute force we will try to find in single pass
       // we will maintain min price so far and highest proft after each day
       // return highest proft
       var minPrice = prices[0]
       var profit = 0
       for(todaysPrice in prices){
        if(todaysPrice < minPrice){minPrice =  todaysPrice}
        val todaysProfit = todaysPrice - minPrice
        if(todaysProfit > profit){profit = todaysProfit}
       }
       return profit
    }
}
