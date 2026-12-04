class Solution {
    public int characterReplacement(String s, int k) {
        int n = s.length();
        Map<Character, Integer> map = new HashMap<>();

        int left = 0, maxChar = 0, longest = 0;

        for (int right = 0; right < n; right++) {
            char c = s.charAt(right);
            map.put(c, map.getOrDefault(c, 0) + 1);

            maxChar = Math.max(maxChar, map.get(c));

            if ((right - left + 1) - maxChar > k) {
                char leftChar = s.charAt(left);
                map.put(leftChar, map.get(leftChar) - 1);
                left++;
            }

            longest = Math.max(longest, right - left + 1);
        }

        return longest;
    }
}