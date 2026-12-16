class Solution {
    public int findMaxK(int[] nums) {
        HashSet<Integer> h=new HashSet<>();
        for(int n:nums){
            h.add(n);
        }
        int m=-1;
        for(int n:nums){
            if(n>0){
                if(h.contains(-n)){
                    m=Math.max(n,m);
                }
            }
        }
    return m;
    }
}