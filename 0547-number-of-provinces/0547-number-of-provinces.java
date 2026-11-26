class Solution {
    public int findCircleNum(int[][] isConnected) {
        int n=isConnected.length;
        boolean[] v=new boolean[n];
        int c=0;
        for(int i=0;i<isConnected.length;i++){
                if(!v[i]){
                    c++;
                    dfs(i,isConnected,v);
                }
        }
        return c;
        }
    public void dfs(int node,int[][] isConnected,boolean[] v){
        v[node]=true;
        for(int i=0;i<isConnected.length;i++){
            if(!v[i]&&isConnected[node][i]==1){
                dfs(i,isConnected,v);
            }
        }
    }
}