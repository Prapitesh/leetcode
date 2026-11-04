class Solution {
    public int majorityElement(int[] nums) {
        HashMap<Integer,Integer> h=new HashMap<>();
        for(int n2:nums){
            h.put(n2,h.getOrDefault(n2,0)+1);
        }
        int a=0;
        int n=nums.length;
        for(int n1:nums){
            if(h.get(n1)>n/2){
                a=n1;
            }
        }
    return a;
    }
}