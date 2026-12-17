class Solution:
    def shipWithinDays(self, weights: List[int], days: int) -> int:
        left = max(weights)
        right = sum(weights)

        while left <= right:
            capacity = (left + right) >> 1
            days_req = 1
            cur_weight = 0

            for weight in weights:
                if cur_weight + weight > capacity:
                    days_req += 1
                    cur_weight = weight
                else:
                    cur_weight += weight

            if days_req > days:
                left = capacity + 1
            else:
                right = capacity - 1

        return left                  