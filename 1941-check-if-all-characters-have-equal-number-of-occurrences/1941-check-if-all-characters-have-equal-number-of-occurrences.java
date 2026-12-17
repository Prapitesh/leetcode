class Solution {
    public boolean areOccurrencesEqual(String s) {
        HashMap<Character,Integer> h=new HashMap<>();
        for(char s1:s.toCharArray()){
            h.put(s1,h.getOrDefault(s1,0)+1);
        }
        int n=s.length();
        int f=-1;
        for(int c:h.values()){
            if(f==-1){
                f=c;
            }
            else if(f!=c){
                return false;
            }
        }
    return true;
    }
}