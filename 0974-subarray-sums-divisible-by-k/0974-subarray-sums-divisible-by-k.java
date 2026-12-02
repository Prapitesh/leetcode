class Solution {
    public int subarraysDivByK(int[] nums, int k) {
         HashMap<Integer,Integer> h=new HashMap<>();
         h.put(0,1);
         int s=0;
         int a=0;
         for(int i=0;i<nums.length;i++){
            s+=nums[i];
            int t=((s%k)+k)%k;
            if(h.containsKey(t)){
                a+=h.get(t);
            }
            h.put(t,h.getOrDefault(t,0)+1);
         }
    return a;
    }
}