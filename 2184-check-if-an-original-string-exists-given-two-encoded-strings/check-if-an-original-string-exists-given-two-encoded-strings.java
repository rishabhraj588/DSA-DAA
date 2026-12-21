
class Solution {
    Boolean[][][] dp = new Boolean[41][41][2001];

    public boolean possiblyEquals(String s1, String s2) {
        return dfs(s1, s2, 0, 0, 1000);
    }

    private boolean dfs(String s1, String s2, int i, int j, int balance) {

        if (i == s1.length() && j == s2.length()) {
            return balance == 1000;
        }

        if (dp[i][j][balance] != null) {
            return dp[i][j][balance];
        }

        boolean ans = false;

        // Parse numbers from s1
        int num = 0;
        for (int k = i; k < s1.length() && Character.isDigit(s1.charAt(k)); k++) {
            num = num * 10 + (s1.charAt(k) - '0');

            if (dfs(s1, s2, k + 1, j, balance + num)) {
                return dp[i][j][balance] = true;
            }
        }

        // Parse numbers from s2
        num = 0;
        for (int k = j; k < s2.length() && Character.isDigit(s2.charAt(k)); k++) {
            num = num * 10 + (s2.charAt(k) - '0');

            if (dfs(s1, s2, i, k + 1, balance - num)) {
                return dp[i][j][balance] = true;
            }
        }

        // Match characters when there is no pending wildcard
        if (balance == 1000 && i < s1.length() && j < s2.length()
                && Character.isLetter(s1.charAt(i))
                && Character.isLetter(s2.charAt(j))
                && s1.charAt(i) == s2.charAt(j)) {

            ans = dfs(s1, s2, i + 1, j + 1, balance);
        }

        // Consume a character from s2 using extra wildcard from s1
        if (balance > 1000 && j < s2.length()
                && Character.isLetter(s2.charAt(j))) {

            ans |= dfs(s1, s2, i, j + 1, balance - 1);
        }

        // Consume a character from s1 using extra wildcard from s2
        if (balance < 1000 && i < s1.length()
                && Character.isLetter(s1.charAt(i))) {

            ans |= dfs(s1, s2, i + 1, j, balance + 1);
        }

        return dp[i][j][balance] = ans;
    }
}
