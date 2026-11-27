class Solution {
    public int lengthOfLIS(int[] nums) {
        int n=nums.length;
        int d[]=new int[n];
        Arrays.fill(d,1);
        int ml=1;
        for(int i=0;i<n;i++){
            for(int j=0;j<i;j++){
                if(nums[j]<nums[i]){
                    d[i]=Math.max(d[i],d[j]+1);
                }
            }
        ml=Math.max(ml,d[i]);
        }
    return ml;
    }
}