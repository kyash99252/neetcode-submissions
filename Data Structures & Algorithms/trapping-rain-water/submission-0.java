class Solution {
    public int trap(int[] height) {
        int n = height.length;

        int[] prevTall = new int[n];
        int[] nextTall = new int[n];

        prevTall[0] = Integer.MIN_VALUE;
        nextTall[n - 1] = Integer.MIN_VALUE;

        for (int i = 1; i < n; i++) {
            prevTall[i] = Math.max(prevTall[i - 1], height[i - 1]);
        }

        for (int i = n - 2; i >= 0; i--) {
            nextTall[i] = Math.max(nextTall[i + 1], height[i + 1]);
        }

        int rainWater = 0;
        for (int i = 0; i < n; i++) {
            if (Math.min(prevTall[i], nextTall[i]) == Integer.MIN_VALUE) continue;

            rainWater += Math.max(Math.min(prevTall[i], nextTall[i]) - height[i], 0);
        }

        return rainWater;
    }
}
