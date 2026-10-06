class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int l=0;
        int s=0;
        int m=Integer.MIN_VALUE;
        int n=nums.length;
        for(int r=0;r<n;r++){
            s+=nums[r];
            if(r-l+1==k){
                m=Math.max(m,s);
                s-=nums[l];
                l++;
            }
        }
    return (double)m/k;
    }
}