class Solution:
    def dailyTemperatures(self, temperatures: List[int]) -> List[int]:
        n = len(temperatures)
        stack = []
        next_great = []
        for i in range(n - 1, -1, -1):
            if not stack:
                next_great.append(0)
                stack.append([temperatures[i], i])
                continue
            
            while stack and temperatures[i] >= stack[-1][0]:
                stack.pop()
            
            if stack:
                next_great.append(stack[-1][1] - i)
            else:
                next_great.append(0)
            
            stack.append([temperatures[i], i])
        
        return next_great[::-1]