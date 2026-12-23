class Solution {
    public long appealSum(String s) {
        int[] lastPos = new int[26];
        Arrays.fill(lastPos, -1);
        long totalAppeal = 0;
        long currAppeal = 0;
        for (int i = 0; i < s.length(); i++) {
            int ch = s.charAt(i) - 'a';
            currAppeal += i - lastPos[ch];
            totalAppeal += currAppeal;
            lastPos[ch] = i;
        }
        return totalAppeal;
    }
}