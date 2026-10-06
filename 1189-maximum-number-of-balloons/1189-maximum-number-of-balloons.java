class Solution {
    public int maxNumberOfBalloons(String text) {
        int f[]=new int[26];
        int n=text.length();
        for(int i=0;i<n;i++){
            f[text.charAt(i)-'a']++;
        }
        int a = Math.min(
    Math.min(f['b' - 'a'], f['a' - 'a']),
    Math.min(
        Math.min(f['l' - 'a'] / 2, f['o' - 'a'] / 2),
        f['n' - 'a']
    )
);
return a;
    }
}