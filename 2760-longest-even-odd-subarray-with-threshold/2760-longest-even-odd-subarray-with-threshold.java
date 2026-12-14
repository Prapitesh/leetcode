class Solution {
    public int longestAlternatingSubarray(int[] nums, int threshold) {
        int l = 0;
        int n = nums.length;
        int m = 0;
        for (int r = 0; r < n; r++) {
            if (nums[r] > threshold) {
                l = r + 1;
                continue;
            }
            if (r > l && nums[r] % 2 == nums[r - 1] % 2) {
                l = r;
            }
            if (nums[l] % 2 != 0) {
                l++;
            }
            if (l <= r) {
                m = Math.max(m, r - l + 1);
            }
        }
        return m;
    }
}