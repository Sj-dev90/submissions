class Solution {
    private String s1;
    private String s2;
    private int n;
    private int m;
    private boolean[][][] visited;
    public boolean possiblyEquals(String s1, String s2) {
        this.s1 = s1;
        this.s2 = s2;
        this.n = s1.length();
        this.m = s2.length();
        this.visited = new boolean[n + 1][m + 1][2000];
        return dfs(0, 0, 0);
    }
    private boolean dfs(int i, int j, int diff) {
        if (i == n && j == m) {
            return diff == 0;
        }
        if (diff == 0 && (i == n || j == m)) {
            return false;
        }
        int offsetDiff = diff + 1000;
        if (visited[i][j][offsetDiff]) {
            return false;
        }
        visited[i][j][offsetDiff] = true;
        if (diff <= 0 && i < n && Character.isDigit(s1.charAt(i))) {
            int val = 0;
            for (int p = i; p < n && Character.isDigit(s1.charAt(p)); p++) {
                val = val * 10 + (s1.charAt(p) - '0');
                if (dfs(p + 1, j, diff + val)) {
                    return true;
                }
            }
            return false;
        }
        if (diff >= 0 && j < m && Character.isDigit(s2.charAt(j))) {
            int val = 0;
            for (int q = j; q < m && Character.isDigit(s2.charAt(q)); q++) {
                val = val * 10 + (s2.charAt(q) - '0');
                if (dfs(i, q + 1, diff - val)) {
                    return true;
                }
            }
            return false;
        }
        if (diff == 0) {
            return s1.charAt(i) == s2.charAt(j) && dfs(i + 1, j + 1, 0);
        }
        if (diff < 0) {
            return i < n && dfs(i + 1, j, diff + 1);
        }
        return j < m && dfs(i, j + 1, diff - 1);
    }
}
