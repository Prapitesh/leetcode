class Solution {
    public int numEquivDominoPairs(int[][] dominoes) {
        int p = 0;
        HashMap<Integer, Integer> h = new HashMap<>();
        for (int i = 0; i < dominoes.length; i++) {
            int a = dominoes[i][0];
            int b = dominoes[i][1];
            if (a > b) {
                int t = a;
                a = b;
                b = t;
            }
            int k = a * 10 + b;
            p += h.getOrDefault(k, 0);
            h.put(k, h.getOrDefault(k, 0) + 1);
        }
        return p;
    }
}