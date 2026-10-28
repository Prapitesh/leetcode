class Solution {
    public String findLongestWord(String s, List<String> dictionary) {
        String b="";
        for(String word:dictionary){
        int i=0;
        int j=0;
        while(i<s.length()&&j<word.length()){
            if(s.charAt(i)==word.charAt(j)){
            j++;
            }
            i++;
        }
        if(j==word.length()){
            if(word.length()>b.length()||(word.length()==b.length()&&word.compareTo(b)<0)){
            b=word;
        }
        }
        }
    return b;
    }
}