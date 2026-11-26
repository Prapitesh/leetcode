class Solution {
    public boolean canPartition(int[] nums) {
        int s=0;
        for(int n:nums){
            s+=n;
        }
        if(s%2!=0){
            return false;
        }
        int t=s/2;
        boolean dp[]=new boolean[t+1];
        dp[0]=true;
        for(int i=0;i<nums.length;i++){
            for(int j=t;j>=nums[i];j--){
                dp[j]=dp[j]||dp[j-nums[i]];
            }
        }
    return dp[t];
    }
}