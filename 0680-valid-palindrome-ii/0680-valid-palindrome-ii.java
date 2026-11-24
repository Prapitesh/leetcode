class Solution {
    public boolean validPalindrome(String s) {
        return is(s,0,s.length()-1);
    }
    public boolean is(String s,int l,int r){
        while(l<r){
            if(s.charAt(l)!=s.charAt(r)){
                return isp(s,l+1,r)||isp(s,l,r-1);
            }
                l++;
                r--;
        }
    return true;
    }
    public boolean isp(String s,int l,int r){
        while(l<r){
            if(s.charAt(l)!=s.charAt(r)){
                return false;
            }
                l++;
                r--;
        }
    return true;
    }
}