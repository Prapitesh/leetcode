class Solution {
    public int maxRepeating(String sequence, String word) {
        int c=0;
        String w=word;
        for(int i=0;i<sequence.length();i++){
        if(sequence.contains(w)){
            c++;
            w=w+word;
        }
        }
        return c;
    }
}