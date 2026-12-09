class Solution {
    public int maxAscendingSum(int[] nums) {
        int s=nums[0];
        int m=nums[0];
        int n=nums.length;
        for(int i=1;i<n;i++){
            if(nums[i]>nums[i-1]){
                s+=nums[i];
            }
            else{
                s=nums[i];
            }
            m=Math.max(s,m);
        }
    return m;
    }
}