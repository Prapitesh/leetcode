class Solution {
     static int fs(int arr[],int x){
        int si=0;
        int ei=arr.length-1;
        int ans=-1;
        while(si<=ei){
            int m=(si+ei)/2;
            if(arr[m]==x){
                ans=m;
                ei=m-1;
            }
            else if(x>arr[m])
            {
                si=m+1;
            }
            else
            {
                ei=m-1;
            }
        } 
        return ans;
    }
    static int fe(int arr[],int x){
        int si=0;
        int ei=arr.length-1;
        int ans=-1;
        int m=0;
        while(si<=ei){
            m=(si+ei)/2;
            if(arr[m]==x){
                ans=m;
                si=m+1;
            }
            else if(x>arr[m])
            {
                si=m+1;
            }
            else
            {
                ei=m-1;
            }
        }
        return ans;
    }
    public int[] searchRange(int[] nums, int target) {
        int s=fs(nums,target);
        int e=fe(nums,target);
        int a[]={s,e};
        return a;
    }
}