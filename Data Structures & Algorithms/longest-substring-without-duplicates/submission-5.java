class Solution {
    public int lengthOfLongestSubstring(String s) {
        Set<Character> window = new HashSet<>();
        int n = s.length();
        int l = 0;
        int r = 0;
        int res = 0;

        while (r < n) {
            while (window.contains(s.charAt(r))) {
                window.remove(s.charAt(l));
                l++;
            }


            window.add(s.charAt(r));
            res = Math.max(window.size(), res);
            r++;
        }

        return res;
    }
}
