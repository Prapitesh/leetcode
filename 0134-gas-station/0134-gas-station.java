class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        int t=0;
        int ta=0;
        int s=0;
        int n=gas.length;
        for(int i=0;i<n;i++){
            int ne=gas[i]-cost[i];
            t+=ne;
            ta+=ne;
            if(ta<0){
                s=i+1;
                ta=0;
            }
        }
        return t>=0?s:-1;
    }
}