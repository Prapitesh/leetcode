class Solution {
    public int findShortestSubArray(int[] nums) {
        HashMap<Integer,Integer> f=new HashMap<>();
        HashMap<Integer,Integer> fi=new HashMap<>();
        HashMap<Integer,Integer> l=new HashMap<>();
        for(int n:nums){
            f.put(n,f.getOrDefault(n,0)+1);
        }
        for(int i=0;i<nums.length;i++){
            if(!fi.containsKey(nums[i])){
                fi.put(nums[i],i);
            }
            l.put(nums[i],i);
        }
        int d=0;
        for(int fr:f.values()){
            d=Math.max(d,fr);
        }
        int mi=Integer.MAX_VALUE;
        for(int n:f.keySet()){
            if(f.get(n)==d){
                int le=l.get(n)-fi.get(n)+1;
                mi=Math.min(mi,le);
            }
        }
    return mi;
    }
}