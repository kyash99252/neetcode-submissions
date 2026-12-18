class Solution:
    def splitArray(self, nums: List[int], k: int) -> int:
        left = max(nums)
        right = sum(nums)

        while left <= right:
            mid = (left + right) >> 1
            subarr = 1
            cur_sum = 0

            for num in nums:
                if cur_sum + num > mid:
                    subarr += 1
                    cur_sum = num
                else:
                    cur_sum += num
            
            if subarr > k:
                left = mid + 1
            else:
                right = mid - 1
        
        return left