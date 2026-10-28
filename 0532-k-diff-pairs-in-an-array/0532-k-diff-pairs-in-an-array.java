class Solution {
    public int findPairs(int[] nums, int k) {
        Arrays.sort(nums);
        int i=0;
        int j=1;
        int c=0;
        while(j<nums.length){
            if(i==j||nums[j]-nums[i]<k){
                j++;
            }
            else if(nums[j]-nums[i]>k){
                i++;
            }
            else{
                c++;
                int le=nums[i];
                int ri=nums[j];
                while(i<nums.length&&nums[i]==le){
                    i++;
                }
                while(j<nums.length&&nums[j]==ri){
                    j++;
                }
            }
        }
    return c;
    }
}