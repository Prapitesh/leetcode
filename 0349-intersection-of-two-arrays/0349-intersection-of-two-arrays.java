class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        HashSet<Integer> h1=new HashSet<>();
        HashSet<Integer> h2=new HashSet<>();
        for(int n1:nums1){
            h1.add(n1);
        }
        for(int n2:nums2){
            h2.add(n2);
        }
        ArrayList<Integer> a=new ArrayList<>();
        for(int n3:h1){
            if(h2.contains(n3)){
                a.add(n3);
            }
        }
    int b[]=new int[a.size()];
    for(int i=0;i<b.length;i++){
        b[i]=a.get(i);
    }
    return b;
    }
}