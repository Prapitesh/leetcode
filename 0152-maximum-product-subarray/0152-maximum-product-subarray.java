class Solution {
    public int maxProduct(int[] nums) {
        int cm=nums[0];
        int cmi=nums[0];
        int mr=nums[0];
        for(int i=1;i<nums.length;i++){
            int c=nums[i];
            int om=cm;
            int omi=cmi;
            cm=Math.max(c,Math.max(om*c,omi*c));
            cmi=Math.min(c,Math.min(om*c,omi*c));
            mr=Math.max(mr,cm);
        }
    return mr;
    }
}