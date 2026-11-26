class Solution {
    public int rob(int[] nums) {
        int n = nums.length;
        if (n == 1)
            return nums[0];
        int x = check(nums, 0, n - 2);
        int y = check(nums, 1, n - 1);
        return Math.max(x, y);
    }

    public int check(int nums[], int start, int end) {
        int x = 0;
        int y = 0;
        for (int i = start; i <= end; i++) {
            int p = x + nums[i];
            int q = y;
            int r = Math.max(p, q);
            x = y;
            y = r;
        }
        return y;
    }
}