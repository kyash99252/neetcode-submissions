class TimeMap:

    def __init__(self):
        self.pair = defaultdict(list)

    def set(self, key: str, value: str, timestamp: int) -> None:
        self.pair[key].append((timestamp, value))

    def get(self, key: str, timestamp: int) -> str:
        temp = self.pair[key]
        left = 0
        right = len(temp) - 1

        while left <= right:
            mid = (left + right) >> 1
            
            if temp[mid][0] == timestamp:
                return temp[mid][1]
            elif temp[mid][0] < timestamp:
                left = mid + 1
            else:
                right = mid - 1
        
        if temp and temp[right][0] <= timestamp:
            return temp[right][1]

        return ""