class Solution {
    public int findMaxConsecutiveOnes(int[] arr) {
        int m=0,c=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]==1){
                c++;
                m=Math.max(m,c);
            }
            else
            {
                c=0;
            }
        }
        return m;
    }
}