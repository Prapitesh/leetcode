class Solution {
    boolean isP(int a[],int d,int sw){
        int cw=0;
        int cn=1;
        for(int i=0;i<a.length;i++){
            cw+=a[i];
            if(cw>sw){
                cn++;
                cw=a[i];
            }
            if(cn>d){
                return false;
            }
        }
    return true;
    }
    public int shipWithinDays(int[] weights, int days) {
         int si=weights[0],ei=0;
         for(int i=0;i<weights.length;i++){
            si=Math.max(weights[i],si);
            ei+=weights[i];
         }
         int a=-1;
         while(si<=ei){
            int m=(si+ei)/2;
            if(isP(weights,days,m)){
                a=m;
                ei=m-1;
            }
            else{
                si=m+1;
            }
         }
    return a;
    }
}