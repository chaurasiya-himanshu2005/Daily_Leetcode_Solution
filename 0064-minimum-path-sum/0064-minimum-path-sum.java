class Solution {
    public int minPathSum(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int[][] dp = new int[m][n];
        return path(0, 0, m - 1, n - 1, grid, dp);
    }
    private int path(int cr, int cc, int er, int ec, int[][] grid, int[][] dp) {
        if(cr > er || cc > ec) return Integer.MAX_VALUE;
        if(cr == er && cc == ec) return grid[cr][cc];
        if(dp[cr][cc] != 0) return dp[cr][cc];
        if(cr == er) return dp[cr][cc] = grid[cr][cc] + path(cr, cc + 1, er, ec, grid, dp);
        else if(cc == ec) return dp[cr][cc] = grid[cr][cc] + path(cr + 1, cc, er, ec, grid, dp);
        else return dp[cr][cc] = grid[cr][cc] + Math.min(path(cr + 1, cc, er, ec, grid, dp), path(cr, cc + 1, er, ec, grid, dp));
    }
}