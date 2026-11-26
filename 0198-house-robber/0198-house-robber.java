class Solution {
    public int rob(int[] nums) {
        int x = 0, y = 0, r = 0;
        int n = nums.length;
        for (int i = 0; i < n; i++) {
            int p = x + nums[i];
            int q = y;
            r = Math.max(p, q);
            x = y;
            y = r;
        }
        return r;
    }
}