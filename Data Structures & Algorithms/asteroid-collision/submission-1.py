class Solution:
    def asteroidCollision(self, asteroids: List[int]) -> List[int]:
        stack = []
        for asteroid in asteroids:
            if not stack:
                stack.append(asteroid)
                continue
            
            if stack[-1] > 0 and asteroid < 0:
                flag = True
                while stack and asteroid * stack[-1] < 0:
                    if abs(asteroid) > stack[-1]:
                        stack.pop()
                    elif abs(asteroid) == stack[-1]:
                        stack.pop()
                        flag = False
                        break
                    else:
                        flag = False
                        break
                
                if flag:
                    stack.append(asteroid)
            else:
                stack.append(asteroid)
        
        return stack