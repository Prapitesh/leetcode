class Solution {
    public boolean isAnagram(String s, String t) {
        char s1[]=s.toCharArray();
        char s2[]=t.toCharArray();
        Arrays.sort(s1);
        Arrays.sort(s2);
    return Arrays.equals(s1,s2);
    //     int f1[]=new int[26];
    //     int f2[]=new int[26];
    //     int m=s.length();
    //     int n=t.length();
    //     for(int i=0;i<m;i++){
    //         f1[s.charAt(i)-'a']++;
    //     }
    //     for(int i=0;i<n;i++){
    //         f2[t.charAt(i)-'a']++;
    //     }
    //     for(int i=0;i<26;i++){
    //         if(f1[i]!=f2[i]){
    //             return false;
    //         }
    //     }
    // return true;
    }
}