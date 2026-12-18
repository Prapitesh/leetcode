class Solution {
    public int maxRepeating(String sequence, String word) {
        int c=0;
        String w=word;
        while(sequence.contains(w)){
            c++;
            w=w+word;
        }
        return c;
    }
}