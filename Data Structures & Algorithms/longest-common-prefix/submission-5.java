class Solution {
    public String longestCommonPrefix(String[] strs) {
        if (strs.length == 0) {
            return "";
        }

        String lcp = "";
        String outer = strs[0];

        for (int i = 0; i < outer.length(); i++) {
            for (int j = 0; j < strs.length; j++) {
                if (i >= strs[j].length() || outer.charAt(i) != strs[j].charAt(i)) {
                    return lcp;
                }
            }

            lcp += outer.charAt(i);
        }

        return lcp;
    }
}