class Solution {
    public int reverse(int x) {
        String n1=Integer.toString(x);
        StringBuilder sb=new StringBuilder();
        int s=0;
        if(n1.charAt(0)=='-'){
                sb.append('-');
                s=1;
            }
        for(int i=n1.length()-1;i>=s;i--){
                sb.append(n1.charAt(i));
        } 
        try{
        int n2=Integer.parseInt(sb.toString());
        return n2;
        }
        catch(Exception e){
            return 0;
        }
    }
}