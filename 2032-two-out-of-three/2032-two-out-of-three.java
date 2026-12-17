class Solution {
    public List<Integer> twoOutOfThree(int[] nums1, int[] nums2, int[] nums3) {
        HashSet<Integer> h1=new HashSet<>();
        HashSet<Integer> h2=new HashSet<>();
        HashSet<Integer> h3=new HashSet<>();
        for(int n:nums1){
            h1.add(n);
        }
        for(int n:nums2){
            h2.add(n);
        }
        for(int n:nums3){
            h3.add(n);
        }
        List<Integer> a=new ArrayList<>();
        HashSet<Integer> h4=new HashSet<>();
        h4.addAll(h1);
        h4.addAll(h2);
        h4.addAll(h3);
        for(int x:h4){
            if(h1.contains(x)&&h2.contains(x)){
                a.add(x);
            }
            else if(h1.contains(x)&&h3.contains(x)){
                a.add(x);
            }
            else if(h2.contains(x)&&h3.contains(x)){
                a.add(x);
            }
            else if(h1.contains(x)&&h2.contains(x)&&h3.contains(x)){
                a.add(x);
            }
        }
    return a;
    }
}