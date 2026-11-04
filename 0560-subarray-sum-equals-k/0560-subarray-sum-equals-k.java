class Solution {
    public int subarraySum(int[] nums, int k) {
        int a=0;
        int c=0;
        int s=0;
        HashMap<Integer,Integer> h=new HashMap<>();
        h.put(0,1);
        for(int n:nums){
            s+=n;
            int t=s-k;
            if(h.containsKey(t)){
                a+=h.get(t);
            }
        h.put(s,h.getOrDefault(s,0)+1);
        }
    return a;
    }
}