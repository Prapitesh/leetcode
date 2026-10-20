class Solution {
    public int maximizeExpressionOfThree(int[] nums) {
        Arrays.sort(nums);
        int l=nums[nums.length-1];
        int s=nums[0];
        int sl=nums[nums.length-2];
        return l+sl-s;
    }
}