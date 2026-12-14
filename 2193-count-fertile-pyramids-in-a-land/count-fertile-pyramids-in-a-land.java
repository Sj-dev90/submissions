class Solution {
    public int countPyramids(int[][] grid) {
        return countDirectional(grid, true) + countDirectional(grid, false);
    }
    private int countDirectional(int[][] grid, boolean regular) {
        int m = grid.length;
        int n = grid[0].length;
        int[] prev = new int[n];
        int total = 0;
        int startRow = regular ? m - 1 : 0;
        int endRow = regular ? -1 : m;
        int step = regular ? -1 : 1;
        for (int r = startRow; r != endRow; r += step) {
            int[] curr = new int[n];
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 1) {
                    if (r != startRow && c > 0 && c < n - 1) {
                        curr[c] = 1 + Math.min(prev[c - 1], Math.min(prev[c], prev[c + 1]));
                    } else {
                        curr[c] = 1;
                    }
                    total += curr[c] - 1;
                }
            }
            prev = curr;
        }
        return total;
    }
}