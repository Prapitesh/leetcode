class Solution {
    public int repeatedNTimes(int[] nums) {
        HashMap<Integer,Integer> h=new HashMap<>();
        for(int n:nums){
            h.put(n,h.getOrDefault(n,0)+1);
        }
        int a=0;
        for(int n:nums){
            if(h.get(n)*2==nums.length){
                a=n;
            }
        }
    return a;
    }
}