class Solution {
    public int longestSubstring(String s, int k) {
        int maxLen = 0;
        for (int targetUnique = 1; targetUnique <= 26; targetUnique++) {
            int left = 0;
            int unique = 0;
            int atLeastK = 0;
            int[] freq = new int[26];
            for (int right = 0; right < s.length(); right++) {
                int idx = s.charAt(right) - 'a';
                if (freq[idx] == 0) {
                    unique++;
                }
                freq[idx]++;
                if (freq[idx] == k) {
                    atLeastK++;
                }
                while (unique > targetUnique) {
                    int leftIdx = s.charAt(left) - 'a';
                    if (freq[leftIdx] == k) {
                        atLeastK--;
                    }
                    freq[leftIdx]--;
                    if (freq[leftIdx] == 0) {
                        unique--;
                    }
                    left++;
                }
                if (unique == targetUnique && atLeastK == targetUnique) {
                    maxLen = Math.max(maxLen, right - left + 1);
                }
            }
        }
        return maxLen;
    }
}