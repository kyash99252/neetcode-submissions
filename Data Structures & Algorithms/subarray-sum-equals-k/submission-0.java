class Solution {
    public int subarraySum(int[] nums, int k) {
        int n = nums.length;
        Map<Integer, Integer> prefixSum = new HashMap<>();

        int curSum = 0, ans = 0;
        prefixSum.put(0, 1);
        for (int num : nums) {
            curSum += num;
            if (prefixSum.containsKey(curSum - k)) {
                ans += prefixSum.get(curSum - k);
            }

            prefixSum.put(curSum, prefixSum.getOrDefault(curSum, 0) + 1);
        }

        return ans;
    }
}