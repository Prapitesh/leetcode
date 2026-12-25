class Solution {
    public int findComplement(int num) {
        int m = Integer.highestOneBit(num) * 2 - 1;
        int r = num ^ m;
        return r;
    }
}