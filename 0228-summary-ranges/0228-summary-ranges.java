class Solution {
    public List<String> summaryRanges(int[] nums) {
        List<String> r=new ArrayList<>();
        if(nums==null||nums.length==0){
            return r;
        }
        int s=nums[0];
        int e=nums[0];
        for(int i=1;i<nums.length;i++){
            if(nums[i]==e+1){
                e=nums[i];
            }
            else{
                if(s==e){
                    r.add(String.valueOf(s));
                }
                else{
                    r.add(s+"->"+e);
                }
                s=nums[i];
                e=nums[i];
            }
        }
        if(s==e){
        r.add(String.valueOf(s));
        }
        else{
        r.add(s+"->"+e);
        }
        return r;
    }
}