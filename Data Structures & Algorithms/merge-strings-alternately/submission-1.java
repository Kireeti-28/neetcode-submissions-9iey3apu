class Solution {
    public String mergeAlternately(String word1, String word2) {
        int m = word1.length();
        int n = word2.length();

        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < Math.min(m, n); i++) {
            sb.append(word1.charAt(i));
            sb.append(word2.charAt(i));
        }

        if (m < n) {
            for (int i = m; i < n; i++) {
                sb.append(word2.charAt(i));
            }
        } else if (n < m) {
            for (int i = n; i < m; i++) {
                sb.append(word1.charAt(i));
            }
        }

        return sb.toString();
    }
}