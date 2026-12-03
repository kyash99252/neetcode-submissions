class Solution {
    public int maxArea(int[] heights) {
        int n = heights.length;
        int area = 0;

        int left = 0, right = n - 1;
        while (left < right) {
            int curArea = Math.min(heights[left], heights[right]) * (right - left);
            area = Math.max(curArea, area);

            if (heights[left] < heights[right]) {
                left++;
            } else {
                right--;
            }
        }

        return area;
    }
}
