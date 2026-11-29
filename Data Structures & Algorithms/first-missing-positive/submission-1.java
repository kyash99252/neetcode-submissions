class Solution {
    public int firstMissingPositive(int[] nums) {
        int n = nums.length;
        int i = 0;

        while (i < n) {
            int val = nums[i];
            if (val > 0 && val <= n && nums[val - 1] != val) {
                int temp = nums[val - 1];
                nums[val - 1] = val;
                nums[i] = temp;
            } else {
                i++;
            }
        }

        for (i = 0; i < n; i++) {
            if (nums[i] != i + 1) {
                return i + 1;
            }
        }

        return n + 1;
    }
}