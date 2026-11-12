class Solution {
    public int subarraySum(int[] nums, int k) {
        HashMap<Integer,Integer> h=new HashMap<>();
        h.put(0,1);
        int n=nums.length;
        int s=0;
        int a=0;
        for(int i=0;i<n;i++){
            s+=nums[i];
            int t=s-k;
            if(h.containsKey(t)){
                a+=h.get(t);
            }
        h.put(s,h.getOrDefault(s,0)+1);
        }
    return a;
    }
}