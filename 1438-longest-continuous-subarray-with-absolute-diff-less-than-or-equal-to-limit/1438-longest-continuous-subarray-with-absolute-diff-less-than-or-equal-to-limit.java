class Solution {
    public int longestSubarray(int[] nums, int limit) {
        Deque<Integer> maxDeque=new ArrayDeque<>();
        Deque<Integer> minDeque=new ArrayDeque<>();
        int left=0;
        int maxLen=0;
        for(int r=0;r<nums.length;r++){
            while (!maxDeque.isEmpty() &&
       nums[maxDeque.peekLast()] <= nums[r]) {
    maxDeque.pollLast();
}
maxDeque.addLast(r);
            while (!minDeque.isEmpty() &&
       nums[minDeque.peekLast()] >= nums[r]) {
    minDeque.pollLast();
}
minDeque.addLast(r);
            while (nums[maxDeque.peekFirst()] - nums[minDeque.peekFirst()] > limit) {
    if (maxDeque.peekFirst() == left) {
        maxDeque.pollFirst();
    }
    if (minDeque.peekFirst() == left) {
        minDeque.pollFirst();
    }
    left++;
}
        maxLen=Math.max(maxLen,r-left+1);
        }
    return maxLen;
    }
}