class Solution {
    public int countDominantElements(int[] nums) {
        int d=0;
        if(nums.length==1){
            return 1;
        }
        if(nums[0]>=nums[1]){
            d++;
        }
        if (nums[nums.length - 1] >= nums[nums.length - 2]) {
    d++;
}
        for(int i=1;i<nums.length-1;i++){
            double r=nums[i-1]+nums[i+1];
            if(2*nums[i]>=r){
                d++;
            }
        }
    return d;
    }
}