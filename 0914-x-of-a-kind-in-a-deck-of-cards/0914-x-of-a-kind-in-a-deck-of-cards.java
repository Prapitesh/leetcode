class Solution {
    public boolean hasGroupsSizeX(int[] deck) {
        HashMap<Integer,Integer> h=new HashMap<>();
        for(int d:deck){
            h.put(d,h.getOrDefault(d,0)+1);
        }
        int g=0;
        for(int f:h.values()){
            g=gc(g,f);
        }
        if(g>1){
            return true;
        }
    return false;
    }
    public int gc(int a,int b){
        if(b==0){
            return a;
        }
        return gc(b,a%b);
    }
}