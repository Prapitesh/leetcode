class Solution {
    public int largestSumAfterKNegations(int[] nums, int k) {
        Arrays.sort(nums);
        int n=nums.length;
        int m=Integer.MAX_VALUE;
        int in=-1;
        int s=0;
        for(int i=0;i<n;i++){
        if(nums[i]<0&&k>0){
            nums[i]=-nums[i];
            k--;
        }
        }
        for(int i=0;i<n;i++){
        if(Math.abs(nums[i])<m){
            m=Math.abs(nums[i]);
            in=i;
        }
        }
        if(k%2==1){
            nums[in]=-nums[in];
        }
        for(int i=0;i<n;i++){
            s+=nums[i];
        }
        return s;
    }
}