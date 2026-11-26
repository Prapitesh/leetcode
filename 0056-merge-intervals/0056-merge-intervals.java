class Solution {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals,(a,b)->Integer.compare(a[0],b[0]));
        ArrayList<int[]> a=new ArrayList<>();
        int n=intervals.length;
        a.add(intervals[0]);
        for(int i=1;i<n;i++){
            int l[]=a.get(a.size()-1);
            int[] c=intervals[i];
            if(c[0]<=l[1]){
                l[1]=Math.max(l[1],c[1]);
            }
            else{
                a.add(c);
;            }
        }
        return a.toArray(new int[a.size()][]);
    }
}