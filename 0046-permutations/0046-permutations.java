class Solution {
    List<List<Integer>> a=new ArrayList<>();
    List<Integer> c=new ArrayList<>();
    boolean u[];
    public List<List<Integer>> permute(int[] nums) {
        int n=nums.length;
        u=new boolean[n];
        df(nums);
        return a;
    }
    void df(int[] n){
        if(c.size()==n.length){
            a.add(new ArrayList<>(c));
            return;
        }
        for(int i=0;i<n.length;i++){
            if(u[i]){
                continue;
            }
            u[i]=true;
            c.add(n[i]);
            df(n);
            c.remove(c.size()-1);
            u[i]=false;
        }
    }
}