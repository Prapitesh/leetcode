class Solution {
    public int findTargetSumWays(int[] nums, int target) {
        int s=0;
        for(int n1:nums){
            s+=n1;
        }
        if(s+target<0||(s+target)%2!=0
        ||Math.abs(target)>s){
            return 0;
        }
        int su=(s+target)/2;
        int dp[]=new int[su+1];
        dp[0]=1;
        for(int n:nums){
        for(int j=su;j>=n;j--){
            dp[j]+=dp[j-n];
        }
        }
    return dp[su];
    }
}