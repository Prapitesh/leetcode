class Solution {
    public String[] uncommonFromSentences(String s1, String s2) {
        String[] s3=s1.split(" ");
        String[] s4=s2.split(" ");
        int m=s3.length;
        int n=s4.length;
        ArrayList<String> r=new ArrayList<>();
        HashMap<String,Integer> h=new HashMap<>();
        for(String s:s3){
            h.put(s,h.getOrDefault(s,0)+1);
        }
        for(String s:s4){
            h.put(s,h.getOrDefault(s,0)+1);
        }
        for(int i=0;i<m;i++){
        if(h.get(s3[i])==1){
            r.add(s3[i]);
        }
    }
    for(int j=0;j<n;j++){
        if(h.get(s4[j])==1){
            r.add(s4[j]);
        }
    }
    return r.toArray(new String[0]);
}
}