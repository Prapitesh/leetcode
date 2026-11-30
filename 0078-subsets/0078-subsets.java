class Solution {
    List<List<Integer>> a=new ArrayList<>();
    List<Integer> c=new ArrayList<>();
    public List<List<Integer>> subsets(int[] nums) {
        df(nums,0);
        return a;
    }
    void df(int[] nums,int s){
        a.add(new ArrayList<>(c));
        for(int i=s;i<nums.length;i++){
        c.add(nums[i]);
        df(nums,i+1);
        c.remove(c.size()-1);
        }
    }
}