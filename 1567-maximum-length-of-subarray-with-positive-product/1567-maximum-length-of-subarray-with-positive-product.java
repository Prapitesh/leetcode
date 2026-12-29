class Solution {
    public int getMaxLen(int[] nums) {
        int p=0;
        int n=0;
        int m=0;
        int n1=nums.length;
        for(int i=0;i<n1;i++){
            int op=p;
            int on=n;
            if(nums[i]>0){
                p=op+1;
                n=on>0?on+1:0;
            }
            else if(nums[i]<0){
                p=on>0?on+1:0;
                n=op+1;
            }
            else{
                p=0;
                n=0;
            }
            m=Math.max(m,p);
        }
    return m;
    }
}