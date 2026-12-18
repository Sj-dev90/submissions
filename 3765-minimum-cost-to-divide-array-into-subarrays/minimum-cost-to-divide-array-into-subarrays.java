class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long[] s = new long[n + 1];
        long[] c = new long[n + 1];
        for (int i = 0; i < n; i++) {
            s[i + 1] = s[i] + nums[i];
            c[i + 1] = c[i] + cost[i];
        }
        long[] f = new long[n + 1];
        int[] dq = new int[n + 1];
        int head = 0;
        int tail = -1;
        for (int i = 1; i <= n; i++) {
            int p = i - 1;
            while (head < tail && isBad(dq[tail - 1], dq[tail], p, c, f)) {
                tail--;
            }
            dq[++tail] = p;
            long slope = s[i] + k;
            while (head < tail
                    && f[dq[head + 1]] - f[dq[head]] <= slope * (c[dq[head + 1]] - c[dq[head]])) {
                head++;
            }
            int j = dq[head];
            f[i] = f[j] + s[i] * (c[i] - c[j]) + (long) k * (c[n] - c[j]);
        }
        return f[n];
    }
    private boolean isBad(int a, int b, int p, long[] c, long[] f) {
        return (f[b] - f[a]) * (c[p] - c[b]) >= (f[p] - f[b]) * (c[b] - c[a]);
    }
}