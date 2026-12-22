class Solution {
    public int lengthOfLongestSubstring(String s) {
        int n=s.length();
        int l=0;
        int m=0;
        HashSet<Character> h=new HashSet<>();
        for(int r=0;r<n;r++){
            while(h.contains(s.charAt(r))){
                h.remove(s.charAt(l));
                l++;
            }
            h.add(s.charAt(r));
            m=Math.max(r-l+1,m);
        }
    return m;
    }
}