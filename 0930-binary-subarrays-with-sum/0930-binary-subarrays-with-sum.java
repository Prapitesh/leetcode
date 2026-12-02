class Solution {
    public int numSubarraysWithSum(int[] nums, int goal) {
        HashMap<Integer,Integer> h=new HashMap<>();
        h.put(0,1);
        int s=0;
        int c=0;
        for(int n:nums){
            s+=n;
            int k=s-goal;
            if(h.containsKey(k)){
                c+=h.getOrDefault(k,0);
            }
        h.put(s,h.getOrDefault(s,0)+1);
        }
    return c;
    }
}