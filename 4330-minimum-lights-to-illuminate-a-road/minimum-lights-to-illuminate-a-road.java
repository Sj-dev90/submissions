class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        for (int i = 0; i < n; i++) {
            int v = lights[i];
            lights[i] = -1;
            if (v > 0) {
                int l = Math.max(0, i - v);
                int r = Math.min(n - 1, i + v);
                if (r > lights[l]) {
                    lights[l] = r;
                }
            }
        }
        int added = 0;
        int reach = -1;
        for (int p = 0; p < n; p++) {
            if (lights[p] > reach) {
                reach = lights[p];
            }
            if (reach < p) {
                added++;
                reach = p + 2;
            }
        }
        return added;
    }
}
