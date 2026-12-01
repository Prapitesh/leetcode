class Solution {
    public int jump(int[] nums) {
        int j=0;
        int l=0;
        int r=0;
        int f=0;
        int n=nums.length;
        while(r<n-1){
            for(int i=l;i<=r;i++){
            f=Math.max(i+nums[i],f);
            }
            j++;
            l=r+1;
            r=f;
            }
    return j;
    }
}