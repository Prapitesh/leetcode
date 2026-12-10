class Solution {
    public int maxDifference(String s) {
        HashMap<Character,Integer> h=new HashMap<>();
        for(int i=0;i<s.length();i++){
            h.put(s.charAt(i),h.getOrDefault(s.charAt(i),0)+1);
        }
        int e=Integer.MAX_VALUE;
        int o=Integer.MIN_VALUE;
        for(int i=0;i<s.length();i++){
            if(h.get(s.charAt(i))%2==1){
                o=Math.max(o,h.get(s.charAt(i)));
            }
            else{
                e=Math.min(e,h.get(s.charAt(i)));
            }
        }
    return o-e;
    }
}