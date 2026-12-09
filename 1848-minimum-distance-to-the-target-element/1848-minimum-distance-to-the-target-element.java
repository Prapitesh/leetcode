class Solution {
    public int getMinDistance(int[] nums, int target, int start) {
        int n=nums.length;
        int a=Integer.MAX_VALUE;
        for(int i=0;i<n;i++){
            if(nums[i]==target){
                a=Math.min(a,Math.abs(i-start));
            }
        }
    return a;
    }
}