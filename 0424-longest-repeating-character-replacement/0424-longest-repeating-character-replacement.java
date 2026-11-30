class Solution {
    public int characterReplacement(String s, int k) {
        int f[]=new int[26];
        int m=0;
        int l=0;
        int a=0;
        for(int r=0;r<s.length();r++){
            f[s.charAt(r)-'A']++;
            m=Math.max(m,f[s.charAt(r)-'A']);
            while((r-l+1)-m>k){
                f[s.charAt(l)-'A']--;
                l++;
            }
            a=Math.max(a,r-l+1);
        }
    return a;
    }
}