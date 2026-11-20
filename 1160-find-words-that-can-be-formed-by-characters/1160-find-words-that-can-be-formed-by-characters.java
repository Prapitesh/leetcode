class Solution {
    public int countCharacters(String[] words, String chars) {
        int f[]=new int[26];
        for(int i=0;i<chars.length();i++){
            f[chars.charAt(i)-'a']++;
        }
        int s=0;
        for(String w:words){
            int f1[]=new int[26];
            for(int i=0;i<w.length();i++){
            f1[w.charAt(i)-'a']++;
        }
        boolean v=true;
        for(int i=0;i<26;i++){
            if(f1[i]>f[i]){
                v=false;
                break;
            }
        }
        if(v){
            s+=w.length();
        }
        }
    return s;
    }
}