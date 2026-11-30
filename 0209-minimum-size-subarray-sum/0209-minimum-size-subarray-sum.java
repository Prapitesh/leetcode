class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int m=Integer.MAX_VALUE;
        int s=0;
        int l=0;
        int n=nums.length;
        for(int r=0;r<n;r++){
            s+=nums[r];
            while(s>=target){
                m=Math.min(m,r-l+1);
                s-=nums[l];
                l++;
            }
        }
    return m==Integer.MAX_VALUE?0:m;
    }
}