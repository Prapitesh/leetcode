class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        int s1=0;
        int s2=0;
        for(int g:gas){
            s1+=g;
        }
        for(int c:cost){
            s2+=c;
        }
        if(s2>s1){
            return -1;
        }
        int t=0;
        int c=0;
        int s=0;
        for(int i=0;i<gas.length;i++){
                int f=gas[i]-cost[i];
                c+=f;
                t+=f;
                if(c<0){
                    s=i+1;
                    c=0;
                }
        }
    return s;
    }
}