class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int sIdx = 0;
        int sLen = s.length();
        for (String word : words) {
            if (word.length() > sLen - sIdx) {
                return false;
            }
            for (int i = 0; i < word.length(); i++) {
                if (s.charAt(sIdx++) != word.charAt(i)) {
                    return false;
                }
            }
            if (sIdx == sLen) {
                return true;
            }
        }
        return false;
    }
}
