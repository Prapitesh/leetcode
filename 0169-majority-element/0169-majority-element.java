class Solution {
    public int majorityElement(int[] nums) {
        HashMap<Integer,Integer> map=new HashMap<>();
        int n1=nums.length;
        for(int n:nums){
        map.put(n,map.getOrDefault(n,0)+1);
        }
        int c=0;
              for(int n:nums){
            if(map.get(n)>n1/2){
                c=n;
            }
        }
        return c;     
    }
}