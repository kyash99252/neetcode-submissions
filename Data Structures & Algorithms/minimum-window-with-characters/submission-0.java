class Solution {
    public String minWindow(String s, String t) {
        if (t.length() > s.length()) return "";

        int[] freqT = new int[52];
        for (char ch : t.toCharArray()) {
            freqT[index(ch)]++;
        }

        int[] freqS = new int[52];
        int l = 0;
        int start = 0, minLen = Integer.MAX_VALUE;

        for (int r = 0; r < s.length(); r++) {
            freqS[index(s.charAt(r))]++;

            while (isValid(freqS, freqT)) {
                if (r - l + 1 < minLen) {
                    minLen = r - l + 1;
                    start = l;
                }
                freqS[index(s.charAt(l))]--;
                l++;
            }
        }

        return minLen == Integer.MAX_VALUE ? "" : s.substring(start, start + minLen);
    }

    private int index(char ch) {
        return Character.isLowerCase(ch) ? ch - 'a' : 26 + ch - 'A';
    }

    private boolean isValid(int[] freqS, int[] freqT) {
        for (int i = 0; i < 52; i++) {
            if (freqS[i] < freqT[i]) return false;
        }
        return true;
    }
}