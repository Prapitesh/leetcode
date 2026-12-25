class Solution {
    public boolean repeatedSubstringPattern(String s) {
        int n=s.length();
        int c=0;
        for(int i=1;i<=n/2;i++){
            if(n%i==0){
                String a=s.substring(0,i);
                if((a.repeat(n/i)).equals(s)){
                    return true;
                }
            }
        }
    return false;
    }
}