class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        int l = 0;
        int r = 0;
        Set<Integer> window = new HashSet<>();


        while (r < nums.length) {
            // System.out.println(window + " " + r + " " + l + " " + k);
            int len = r - l;
            window.add(nums[r]);

            if (len + 1 != window.size()) return true;

            if (len == k) {
                window.remove(nums[l]);
                l++;
            }

            r++;
        }

        return false;
    }
}