class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        boolean[][] canMatch = new boolean[128][128];
        for (int c = 0; c < 128; c++) {
            canMatch[c][c] = true;
        }
        for (char[] map : mappings) {
            canMatch[map[0]][map[1]] = true;
        }
        char[] sChars = s.toCharArray();
        char[] subChars = sub.toCharArray();
        int n = sChars.length;
        int m = subChars.length;
        for (int i = 0; i <= n - m; i++) {
            boolean matched = true;
            for (int j = 0; j < m; j++) {
                if (!canMatch[subChars[j]][sChars[i + j]]) {
                    matched = false;
                    break;
                }
            }
            if (matched) {
                return true;
            }
        }
        return false;
    }
}