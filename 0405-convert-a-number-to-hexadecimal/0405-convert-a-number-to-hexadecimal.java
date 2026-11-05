class Solution {
    public String toHex(int num) {
        if(num==0) return "0";
        char[] h="0123456789abcdef".toCharArray();
        String s="";
        while(num!=0){
            int r=num&15;
            s=h[r]+s;
            num>>>=4;
        }
    return s;
    }
}