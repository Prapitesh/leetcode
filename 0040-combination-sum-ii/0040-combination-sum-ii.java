class Solution {
    List<List<Integer>> a=new ArrayList<>();
    List<Integer> c=new ArrayList<>();
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);
        dfs(candidates,target,0);
        return a;
    }
    void dfs(int[] ca,int t,int in){
        if(t==0){
            a.add(new ArrayList<>(c));
            return;
        }
        if(t<0){
            return;
        }
        for(int i=in;i<ca.length;i++){
            if(i>in&&ca[i]==ca[i-1]){
                continue;
            }
        c.add(ca[i]);
        dfs(ca,t-ca[i],i+1);
        c.remove(c.size()-1);
        }
    }
}