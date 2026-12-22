class Solution {
    int[] row = {-1, 1, 0, 0};
    int[] cols = {0, 0, -1, 1};

    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int oldColor = image[sr][sc];
        
        if (oldColor == color) {
            return image;
        }
        
        solve(sr, sc, image, color, oldColor);
        return image;
    }

    private void solve(int r, int c, int[][] image, int color, int oldColor) {
        image[r][c] = color;
        int n = image.length;
        int m = image[0].length;

        for (int i = 0; i < 4; i++) {
            int ni = r + row[i];
            int nj = c + cols[i];

            if (ni >= 0 && ni < n && nj >= 0 && nj < m && image[ni][nj] == oldColor) {
                solve(ni, nj, image, color, oldColor);
            }
        }
    }
}
