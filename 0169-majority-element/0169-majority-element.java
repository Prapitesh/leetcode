class Solution {
    public int majorityElement(int[] nums) {
        int ca=0;
        int c=0;
        int n=nums.length;
        for(int i=0;i<n;i++){
            if(c==0){
                ca=nums[i];
            }
            if(ca==nums[i]){
                c++;
            }
            else{
                c--;
            }
        }
    return ca;
    }
}