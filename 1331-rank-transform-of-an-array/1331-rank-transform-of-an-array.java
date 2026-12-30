class Solution {
    public int[] arrayRankTransform(int[] arr) {
        int []t=arr.clone();
        Arrays.sort(t);
        int r=1;
        HashMap<Integer,Integer> h=new HashMap<>();
        for(int i=0;i<t.length;i++){
            if(i>0&&t[i]!=t[i-1]){
                r++;
            }
                h.put(t[i],r);
        }
    for(int i=0;i<arr.length;i++){
        arr[i]=h.get(arr[i]);
    }
    return arr;
    }
}