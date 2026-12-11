class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();
        if (n > m) {
            return false;
        }

        int a = 0; // matched length of s with 0 replacements
        int b = 0; // matched length of s with at most 1 replacement

        for (int i = 0; i < m; i++) {
            char ch = t.charAt(i);

            // Option 1: advance b if s[b] matches ch
            // Option 2: use replacement at s[a] to match ch (after matching s[0..a-1])
            int nextB = (b < n && s.charAt(b) == ch) ? b + 1 : b;
            b = Math.max(nextB, Math.min(n, a + 1));

            if (a < n && s.charAt(a) == ch) {
                a++;
            }

            if (b == n) {
                return true;
            }
        }

        return b == n;
    }
}