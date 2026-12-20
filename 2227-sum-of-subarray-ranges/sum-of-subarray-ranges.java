class Solution {
    public long subArrayRanges(int[] nums) {
        int n = nums.length;
        int[] stack = new int[n];
        long sum = 0;
        int top = -1;
        for (int right = 0; right <= n; right++) {
            while (top >= 0 && (right == n || nums[stack[top]] <= nums[right])) {
                int mid = stack[top--];
                int left = (top == -1) ? -1 : stack[top];
                sum += (long) nums[mid] * (mid - left) * (right - mid);
            }
            if (right < n) {
                stack[++top] = right;
            }
        }
        top = -1;
        for (int right = 0; right <= n; right++) {
            while (top >= 0 && (right == n || nums[stack[top]] >= nums[right])) {
                int mid = stack[top--];
                int left = (top == -1) ? -1 : stack[top];
                sum -= (long) nums[mid] * (mid - left) * (right - mid);
            }
            if (right < n) {
                stack[++top] = right;
            }
        }
        return sum;
    }
}
