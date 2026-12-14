class Solution:
    def searchMatrix(self, matrix: List[List[int]], target: int) -> bool:
        left = 0
        right = len(matrix) - 1
        while left <= right:
            mid = (left + right) >> 1
            if matrix[mid][0] == target:
                return True
            elif matrix[mid][0] < target:
                left = mid + 1
            else:
                right = mid - 1
        
        a = 0
        b = len(matrix[0]) - 1
        while a <= b:
            mid = (a + b) >> 1
            if matrix[right][mid] == target:
                return True
            elif matrix[right][mid] < target:
                a = mid + 1
            else:
                b = mid - 1
        
        return False