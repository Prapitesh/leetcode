class Solution {
    public int findLucky(int[] arr) {
        int q=-1;
        HashMap<Integer,Integer> h=new HashMap<>();
        int n=arr.length;
        for(int i=0;i<n;i++){
            h.put(arr[i],h.getOrDefault(arr[i],0)+1);
        }
        for(int i=0;i<n;i++){
            if(h.get(arr[i])==arr[i]){
                q=Math.max(q,arr[i]);
            }
        }
    return q;
    }
}