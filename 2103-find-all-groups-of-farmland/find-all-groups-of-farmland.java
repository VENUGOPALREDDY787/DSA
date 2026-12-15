class Solution {

    int minRow, minCol, maxRow, maxCol;

    public int[][] findFarmland(int[][] land) {

        int n = land.length;
        int m = land[0].length;

        boolean[][] vis = new boolean[n][m];

        List<int[]> list = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {

                if (!vis[i][j] && land[i][j] == 1) {

                    minRow = i;
                    minCol = j;
                    maxRow = i;
                    maxCol = j;

                    dfs(i, j, vis, land);

                    list.add(new int[]{
                        minRow, minCol, maxRow, maxCol
                    });
                }
            }
        }

        return list.toArray(new int[list.size()][]);
    }

    public void dfs(int i, int j, boolean[][] vis, int[][] land) {

        int n = land.length;
        int m = land[0].length;

        if (i < 0 || j < 0 || i >= n || j >= m ||
            vis[i][j] || land[i][j] == 0) {
            return;
        }

        vis[i][j] = true;

        minRow = Math.min(minRow, i);
        minCol = Math.min(minCol, j);
        maxRow = Math.max(maxRow, i);
        maxCol = Math.max(maxCol, j);

        dfs(i + 1, j, vis, land);
        dfs(i - 1, j, vis, land);
        dfs(i, j + 1, vis, land);
        dfs(i, j - 1, vis, land);
    }
}