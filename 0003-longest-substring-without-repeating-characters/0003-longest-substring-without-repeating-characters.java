class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashSet<Character> h=new HashSet<>();
        int l=0;
        int a=0;
        int n=s.length();
        for(int r=0;r<n;r++){
            while(h.contains(s.charAt(r))){
                h.remove(s.charAt(l));
                l++;
            }
            a=Math.max(a,r-l+1);
            h.add(s.charAt(r));
        }
    return a;
    }
}