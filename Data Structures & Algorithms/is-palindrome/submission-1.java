class Solution {
    public String norimalizeString(String s) {
        StringBuilder sb = new StringBuilder();

        s = s.toLowerCase();

        for (char c: s.toCharArray()) {
            if (Character.isLetterOrDigit(c)) {
                sb.append(c);
            }
        }

        System.out.println(sb.toString());
        return sb.toString();
    }

    public boolean isPalindrome(String s) {
        String normString = norimalizeString(s);

        int n = normString.length();

        for (int i = 0; i < n / 2; i++) {
            if (normString.charAt(i) != normString.charAt(n - i - 1)) {
                return false;
            }
        }

        return true;
    }
}
