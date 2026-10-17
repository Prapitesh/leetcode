class Solution {
    public int singleNumber(int[] nums) {
        HashMap<Integer,Integer> h=new HashMap<>();
        int n=nums.length;
        for(int n1:nums){
            h.put(n1,h.getOrDefault(n1,0)+1);
        }
        int r=0;
        for(int n2:nums){
            if(h.get(n2)==1){
                r=n2;
            }
        }
    return r;
    }
}