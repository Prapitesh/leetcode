
class Solution {
    public String originalDigits(String s) {
        int[] f = new int[26];
        int[] c = new int[10];
        for (int i = 0; i < s.length(); i++) {
            f[s.charAt(i) - 'a']++;
        }
        c[0] = f['z' - 'a'];
        f['z' - 'a'] -= c[0];
        f['e' - 'a'] -= c[0];
        f['r' - 'a'] -= c[0];
        f['o' - 'a'] -= c[0];
        c[2] = f['w' - 'a'];
        f['t' - 'a'] -= c[2];
        f['w' - 'a'] -= c[2];
        f['o' - 'a'] -= c[2];
        c[4] =f['u' - 'a'];
        f['f' - 'a'] -= c[4];
        f['o' - 'a'] -= c[4];
        f['u' - 'a'] -= c[4];
        f['r' - 'a'] -= c[4];
        c[6] = f['x' - 'a'];
        f['s' - 'a'] -= c[6];
        f['i' - 'a'] -= c[6];
        f['x' - 'a'] -= c[6];
        c[8] = f['g' - 'a'];
        f['e' - 'a'] -= c[8];
        f['i' - 'a'] -= c[8];
        f['g' - 'a'] -= c[8];
        f['h' - 'a'] -= c[8];
        f['t' - 'a'] -= c[8];
        c[3] = f['h' - 'a'];
        f['t' - 'a'] -= c[3];
        f['h' - 'a'] -= c[3];
        f['r' - 'a'] -= c[3];
        f['e' - 'a'] -= 2 * c[3];
        c[5] = f['f' - 'a'];
        f['f' - 'a'] -= c[5];
        f['i' - 'a'] -= c[5];
        f['v' - 'a'] -= c[5];
        f['e' - 'a'] -= c[5];
        c[7] =f['s' - 'a'];
        f['s' - 'a'] -= c[7];
        f['e' - 'a'] -= 2 * c[7];
        f['v' - 'a'] -= c[7];
        f['n' - 'a'] -= c[7];
        c[1] = f['o' - 'a'];
        f['o' - 'a'] -= c[1];
        f['n' - 'a'] -= c[1];
        f['e' - 'a'] -= c[1];
        c[9] = f['i' - 'a'];
        f['n' - 'a'] -= 2 * c[9];
        f['i' - 'a'] -= c[9];
        f['e' - 'a'] -= c[9];
        StringBuilder ans = new StringBuilder();
        for (int i = 0; i < 10; i++) {
            while (c[i] > 0) {
                ans.append(i);
                c[i]--;
            }
        }
        return ans.toString();
    }
}
