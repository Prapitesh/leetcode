class Solution {
    public boolean canConstruct(String ransomNote, String magazine) {
        int a[]=new int[26];
        int b[]=new int[26];
        int m=ransomNote.length();
        int n=magazine.length();
        for(int i=0;i<m;i++){
            a[ransomNote.charAt(i)-'a']++;
        }
        for(int j=0;j<n;j++){
            b[magazine.charAt(j)-'a']++;
        }
        for(int i=0;i<26;i++){
            if(a[i]>b[i]){
                return false;
            }
        }
    return true;
    }
}