class Solution {
    public String[] findRestaurant(String[] list1, String[] list2) {
        int l1=list1.length;
        int l2=list2.length;
        int m=Integer.MAX_VALUE;
        List<String> r=new ArrayList<>();
        for(int i=0;i<l1;i++){
            for(int j=0;j<l2;j++){
                int s=i+j;
                if(list1[i].equals(list2[j])){
                    if (s < m) {
    m = s;
    r.clear();
    r.add(list1[i]);
} else if (s == m) {
    r.add(list1[i]);
}
                }
            }
        }
    return r.toArray(new String[0]);
    }
}