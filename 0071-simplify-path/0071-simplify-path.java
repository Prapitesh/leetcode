class Solution {
    public String simplifyPath(String path) {
        String a[] = path.split("/");
        Deque<String> s = new ArrayDeque<>();
        for (String q : a) {
            if (q.equals("") || q.equals(".")) {
                continue;
            } else if (q.equals("..")) {
                if (!s.isEmpty()) {
                    s.pop();
                }
            } else {
                s.push(q);
            }
        }
        StringBuilder sb = new StringBuilder();
        Iterator<String> it = s.descendingIterator();

        while (it.hasNext()) {
            sb.append("/");
            sb.append(it.next());
        }
        return sb.length() == 0 ? "/" : sb.toString();
    }
}