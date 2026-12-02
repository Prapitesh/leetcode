class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int m=s1.length();
        int n=s2.length();
        if(m>n){
            return false;
        }
        int f1[]=new int[26];
        for(int i=0;i<m;i++){
            f1[s1.charAt(i)-'a']++;
        }
        int f2[]=new int[26];
        int l=0;
        for(int r=0;r<n;r++){
            f2[s2.charAt(r)-'a']++;
            if(r-l+1>m){
                f2[s2.charAt(l)-'a']--;
                l++;
            }
        if(r-l+1==m){
            if(Arrays.equals(f1,f2)){
                return true;
            }
        }
        }
    return false;
    }
}