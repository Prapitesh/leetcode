class Solution {
    public boolean checkSubarraySum(int[] nums, int k) {
        HashMap<Integer,Integer> h=new HashMap<>();
        h.put(0,-1);
        int s=0;
        int n=nums.length;
        for(int i=0;i<n;i++){
            s+=nums[i];
            int d=s%k;
            if(h.containsKey(d)){
                if(i-h.get(d)>=2){
                    return true;
                }
            }
            else{
                    h.put(d,i);
                }
        }
    return false;
    }
}