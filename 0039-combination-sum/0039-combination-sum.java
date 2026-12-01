class Solution {
    List<List<Integer>> l=new ArrayList<>();
    List<Integer> c=new ArrayList<>();
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        df(candidates,target,0);
        return l;
    }
    void df(int[] ca,int ta,int st){
        if(ta==0){
            l.add(new ArrayList<>(c));
        }
        if(ta<0){
            return;
        }
        for(int i=st;i<ca.length;i++){
            c.add(ca[i]);
            df(ca,ta-ca[i],i);
            c.remove(c.size()-1);
        }
    }
}