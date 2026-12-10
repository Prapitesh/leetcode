class Solution {
    public int countWords(String[] words1, String[] words2) {
        HashMap<String, Integer> h1 = new HashMap<>();
        HashMap<String, Integer> h2 = new HashMap<>();
        for (String w1 : words1) {
            h1.put(w1, h1.getOrDefault(w1, 0) + 1);
        }
        for (String w2 : words2) {
            h2.put(w2, h2.getOrDefault(w2, 0) + 1);
        }
        int c = 0;
        for (String w3 : words1) {
            if (h1.get(w3) == 1 && h2.getOrDefault(w3, 0) == 1) {
                c++;
            }
        }
        return c;
    }
}