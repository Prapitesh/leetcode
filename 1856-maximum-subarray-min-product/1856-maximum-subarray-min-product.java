class Solution {
    public int maxSumMinProduct(int[] nums) {
        long m=0;
        int mo=1_000_000_007;
        int n=nums.length;
        long p[]=new long[n+1];
        for(int i=0;i<n;i++){
            p[i+1]=p[i]+nums[i];
        }
        Stack<Integer> st=new Stack<>();
        for(int i=0;i<=n;i++){
            while(!st.isEmpty()&&(i==n||nums[st.peek()]>nums[i])){
                int j=st.pop();
                int l=st.isEmpty()?0:st.peek()+1;
                long s=p[i]-p[l];
                long pr=(long)nums[j]*s;
                m=Math.max(m,pr);
            }
        if(i<n){
            st.push(i);
        }
        }
    return (int)(m%mo);
    }
}