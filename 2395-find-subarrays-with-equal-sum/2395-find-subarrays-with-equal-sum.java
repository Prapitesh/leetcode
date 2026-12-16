class Solution {
    public boolean findSubarrays(int[] nums) {
        int n=nums.length;
        HashSet<Integer> h=new HashSet<>();
        for(int r=0;r<n-1;r++){
            int s=nums[r]+nums[r+1];
                if(h.contains(s)){
                    return true;
                }
            h.add(s);
        }
    return false;
    }
}