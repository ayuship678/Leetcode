class Solution {
    public int countPyramids(int[][] grid) {

        int m = grid.length;

        int[][] flipped = new int[m][];

        for (int i = 0; i < m; i++) {
            flipped[i] = grid[m - 1 - i];
        }

        return count(grid) + count(flipped);
    }

    private int count(int[][] g) {

        int m = g.length;
        int n = g[0].length;

        int[][] dp = new int[m][n];

        int total = 0;

        for (int i = m - 1; i >= 0; i--) {

            for (int j = 0; j < n; j++) {

                if (g[i][j] == 0) continue;

                if (i == m - 1 || j == 0 || j == n - 1) {
                    dp[i][j] = 1;
                } 
                else {

                    dp[i][j] = 1 + Math.min(
                        dp[i + 1][j - 1],
                        Math.min(
                            dp[i + 1][j],
                            dp[i + 1][j + 1]
                        )
                    );
                }

                total += dp[i][j] - 1;
            }
        }

        return total;
    }
}