class Solution:
    def maxProfit(self, prices: List[int]) -> int:
        curr = 0
        prev = prices[0]
        for i in prices:
            if i > prev:
              curr = max(curr, i - prev)
            else:
              prev = i 
       
        return curr
