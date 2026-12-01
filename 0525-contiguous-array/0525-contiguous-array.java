class Solution {
    public int findMaxLength(int[] nums) {
        int a=0;
        int s=0;
        int n=nums.length;
        HashMap<Integer,Integer> h=new HashMap<>();
        h.put(0,-1);
        for(int i=0;i<n;i++){
            int d=nums[i]==1?s++:s--;
            if(h.containsKey(s)){
                a=Math.max(a,i-h.get(s));
            }
            else{
            h.put(s,i);
            }  
        }
        return a;
    }
}