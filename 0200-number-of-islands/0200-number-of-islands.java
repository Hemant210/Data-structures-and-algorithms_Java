class Solution {
    private void DFS(int i, int j, boolean vis[][], char[][] grid, int n, int m) {
        if (i < 0 || j < 0 || i >= n || j >= m || vis[i][j] || grid[i][j] != '1') {
            return;
        }

        vis[i][j] = true;
        DFS(i - 1, j, vis, grid, n, m);
        DFS(i, j + 1, vis, grid, n, m);
        DFS(i, j - 1, vis, grid, n, m);
        DFS(i + 1, j, vis, grid, n, m);
    }

    public int numIslands(char[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        int island = 0;

        boolean visited[][] = new boolean[n][m];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (grid[i][j] == '1' && !visited[i][j]) {
                    DFS(i, j, visited, grid, n, m);
                    island++;
                }
            }
        }

        return island;
    }
}