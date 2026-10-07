class Solution {
    public boolean backspaceCompare(String s, String t) {
        StringBuilder sb=new StringBuilder();
        StringBuilder sb1=new StringBuilder();
        for(char s1:s.toCharArray()){
            if(s1=='#'){
                if(sb.length()>0){
                    sb.deleteCharAt(sb.length()-1);
                }
            }
                else{
                    sb.append(s1);
                }
            }
        for(char t1:t.toCharArray()){
            if(t1=='#'){
                if(sb1.length()>0){
                    sb1.deleteCharAt(sb1.length()-1);
                }}
                else{
                    sb1.append(t1);
            }
        }
        if(sb.toString().equals(sb1.toString())){
            return true;
        }
    return false;
    }
}