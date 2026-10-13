class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length()!=t.length()){
            return false;
        }
       HashMap<Character,Integer> h1=new HashMap<>();
       HashMap<Character,Integer> h2=new HashMap<>();
       for(char c1:s.toCharArray()){
        h1.put(c1,h1.getOrDefault(c1,0)+1);
       } 
       for(char c2:t.toCharArray()){
        h2.put(c2,h2.getOrDefault(c2,0)+1);
       }
       for(char c:h1.keySet()){
        if(!h1.get(c).equals(h2.get(c))){
            return false;
        }
       }
    return true;
    }
}