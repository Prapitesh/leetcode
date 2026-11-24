class Solution {
    public int countBinarySubstrings(String s) {
        int a=0;
        int p=0;
        int c=1;
        for(int i=1;i<s.length();i++){
            if(s.charAt(i)==s.charAt(i-1)){
                c++;
            }
            else{
                a+=Math.min(p,c);
                p=c;
                c=1;
            }
        }
    return a+Math.min(p,c);
    }
}