class Solution {
    public int longestOnes(int[] nums, int k) {
        int l=0;
        int z=0;
        int a=0;
        int n=nums.length;
        for(int r=0;r<n;r++){
            if(nums[r]==0){
                z++;
                while(z>k){
                    if(nums[l]==0){
                        z--;
                    }
                l++;
                }
            }
            a=Math.max(a,r-l+1);
        }
    return a;
    }
}