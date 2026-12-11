class Solution:
    def carFleet(self, target: int, position: List[int], speed: List[int]) -> int:
        fleet = list(zip(position, speed))
        fleet.sort(key=lambda x: -x[0])

        stack = []
        for car in fleet:
            pred_time = (target - car[0]) / car[1]
            if stack and pred_time <= stack[-1]:
                continue
            else:
                stack.append(pred_time)
        
        return len(stack)