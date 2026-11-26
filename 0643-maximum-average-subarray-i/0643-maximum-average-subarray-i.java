class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int l=0;
        int n=nums.length;
        int s=0;
        double m=Integer.MIN_VALUE;
        for(int r=0;r<n;r++){
            s+=nums[r];
            while(r-l+1>k){
                s-=nums[l];
                l++;
            }
            if(r-l+1==k){
            m=Math.max(m,s);
            }
        }
    return m/k;
    }
}