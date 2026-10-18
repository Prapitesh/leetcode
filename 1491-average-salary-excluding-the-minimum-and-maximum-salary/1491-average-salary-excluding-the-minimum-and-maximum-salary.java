class Solution {
    public double average(int[] salary) {
        long m=Long.MIN_VALUE;
        long n=Long.MAX_VALUE;
        for(long s:salary){
            if(s>m){
                m=s;
            }
            if(s<n){
                n=s;
            }
        }
        long s1=0;
        long c=0;
        double avg;
        for(long s:salary){
            if(s==m||s==n){
                continue;
            }
            s1+=s;
            c++;
        }
        avg=(double)s1/c;
    return avg;
    }
}