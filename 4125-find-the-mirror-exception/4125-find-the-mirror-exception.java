class Solution {
    public int findMirrorException(int[] nums) {
        HashSet<Integer> h = new HashSet<>();
        int d1 = -1;
        for (int n : nums) {
            h.add(n);
        }
        for (int n : nums) {
            int r = 0;
            int t = n;
            while (t != 0) {
                int d = t % 10;
                r = r * 10 + d;
                t /= 10;
            }
            if (h.contains(r)) {
                continue;
            } else {
                d1 = n;
            }
        }
        return d1;
    }
}