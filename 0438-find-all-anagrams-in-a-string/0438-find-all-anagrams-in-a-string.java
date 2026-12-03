class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        int m=s.length();
        int n=p.length();
        int f1[]=new int[26];
        int f2[]=new int[26];
        int l=0;
        for(int i=0;i<n;i++){
            f1[p.charAt(i)-'a']++;
        }
        List<Integer> l1=new ArrayList<>();
        for(int r=0;r<m;r++){
            f2[s.charAt(r)-'a']++;
            while(r-l+1>n){
                f2[s.charAt(l)-'a']--;
                l++;
            }
            if(Arrays.equals(f1,f2)){
                l1.add(l);
            }
        }
    return l1;
    }
}