class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        int n = nums.length;
        Map<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i <= Math.min(k, n - 1); i++) {
            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
            if (map.get(nums[i]) > 1) {
                return true;
            }
        }

        int left = 0, right = k + 1;
        while (right < n) {
            if (map.get(nums[left]) == 1) {
                map.remove(nums[left]);
            } else {
                map.put(nums[left], map.get(nums[left]) - 1);
            }

            map.put(nums[right], map.getOrDefault(nums[right], 0) + 1);

            if (map.get(nums[right]) > 1) return true;

            left++;
            right++;
        }

        return false;
    }
}