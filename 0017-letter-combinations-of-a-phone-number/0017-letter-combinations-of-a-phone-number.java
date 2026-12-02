class Solution {
    List<String> a=new ArrayList<>();
    public List<String> letterCombinations(String digits) {
        String[] m={"","","abc","def","ghi","jkl","mno","pqrs","tuv","wxyz"};
        df(digits,0,"",m);
        return a;
    }
    void df(String d,int i,String m1,String[] m2){
        if(i==d.length()){
            a.add(m1);
            return;
        }
        String t=m2[d.charAt(i)-'0'];
        for(int j=0;j<t.length();j++){
        df(d,i+1,m1+t.charAt(j),m2);
        }
    }
}