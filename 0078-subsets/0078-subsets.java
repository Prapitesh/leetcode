class Solution {
    List<List<Integer>> a=new ArrayList<>();
    List<Integer> c=new ArrayList<>();
    public List<List<Integer>> subsets(int[] nums) {
        df(nums,0);
        return a;
    }
    void df(int[] n,int s){
a.add(new ArrayList<>(c));
for(int i=s;i<n.length;i++){
    c.add(n[i]);
    df(n,i+1);
    c.remove(c.size()-1);
}
    }
}