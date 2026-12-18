class Solution {
    public String shiftingLetters(String s, int[] shifts) {
        int su=0;
        StringBuilder s1=new StringBuilder();
        for(int i=shifts.length-1;i>=0;i--){
            su=(su+shifts[i])%26;
            char c=s.charAt(i);
            char ch=(char)('a'+(c-'a'+su)%26);
            s1.append(ch);
        }
    return s1.reverse().toString();
    }
}