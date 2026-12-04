class Solution {
    public List<Integer> findClosestElements(int[] arr, int k, int x) {
        int n = arr.length;
        int minLeft = 0, minRight = k - 1;

        int minDiff = 0;
        for (int i = 0; i < k; i++) {
            minDiff += Math.abs(arr[i] - x);
        }

        int left = 0, right = k;
        while (right < n) {
            int curDiff = minDiff - Math.abs(arr[left] - x) + Math.abs(arr[right] - x);
            if (curDiff < minDiff) {
                minLeft = left + 1;
                minRight = right;
            }
            left++;
            right++;
        }

        List<Integer> ans = new LinkedList<>();
        for (int i = minLeft; i <= minRight; i++) {
            ans.add(arr[i]);
        }

        return ans;
    }
}