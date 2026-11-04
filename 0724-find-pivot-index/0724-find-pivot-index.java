class Solution {
    public int pivotIndex(int[] nums) {
        int l=0;
        int s=0;
        int n=nums.length;
        for(int i=0;i<n;i++){
            s+=nums[i];
        }
        for(int i=0;i<n;i++){
            int r=s-l-nums[i];
            if(l==r){
                return i;
            }
            l+=nums[i];
        }
    return -1;
    }
}