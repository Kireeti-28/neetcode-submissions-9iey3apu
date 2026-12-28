class Solution {
    private void swap(char[] s, int x, int y) {
        char tmp = s[x];
        s[x] = s[y];
        s[y] = tmp;
    }

    public void reverseString(char[] s) {
        int n = s.length;

        for (int i = 0; i < n / 2; i++) {
            swap(s, i, n - i - 1);
        }
    }
}