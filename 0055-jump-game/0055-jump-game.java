class Solution {
    public boolean canJump(int[] nums) {
        int f=0;
        int n=nums.length;
        for(int i=0;i<n;i++){
            if(i>f) return false;
            f=Math.max(f,i+nums[i]);
            if(f>=n-1) return true;
        }
    return true;
    }
}