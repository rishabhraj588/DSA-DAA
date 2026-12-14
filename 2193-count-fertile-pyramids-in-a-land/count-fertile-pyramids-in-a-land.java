
class Solution {

    public int countPyramids(int[][] grid) {

        int m = grid.length;
        int n = grid[0].length;

        int ans = 0;

        // Count normal pyramids
        ans += count(grid, m, n);

        // Reverse the grid vertically to count inverse pyramids
        for (int i = 0; i < m / 2; i++) {
            int[] temp = grid[i];
            grid[i] = grid[m - 1 - i];
            grid[m - 1 - i] = temp;
        }

        // Count inverse pyramids
        ans += count(grid, m, n);

        return ans;
    }

    private int count(int[][] grid, int m, int n) {

        int[][] dp = new int[m][n];

        int count = 0;

        // Process from bottom to top
        for (int i = m - 1; i >= 0; i--) {

            for (int j = 0; j < n; j++) {

                if (grid[i][j] == 1) {

                    if (i == m - 1 || j == 0 || j == n - 1) {
                        dp[i][j] = 1;
                    } else {
                        dp[i][j] = 1 + Math.min(
                            dp[i + 1][j - 1],
                            Math.min(
                                dp[i + 1][j],
                                dp[i + 1][j + 1]
                            )
                        );
                    }

                    count += dp[i][j] - 1;
                }
            }
        }

        return count;
    }
}
