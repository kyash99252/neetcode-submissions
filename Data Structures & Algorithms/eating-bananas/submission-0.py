class Solution:
    def minEatingSpeed(self, piles: List[int], h: int) -> int:
        left = 1
        right = max(piles)

        while left <= right:
            rate = (left + right) >> 1

            time_req = 0
            for pile in piles:
                time_req += math.ceil(pile / rate)
            
            if time_req > h:
                left = rate + 1
            else:
                right = rate - 1
        
        return right + 1