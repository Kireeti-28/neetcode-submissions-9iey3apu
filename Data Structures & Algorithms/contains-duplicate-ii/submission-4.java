class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        int l = 0;
        int r = 0;
        Set<Integer> window = new HashSet<>();

        while (r < nums.length) {
            int len = r - l;
            if (!window.add(nums[r])) return true;

            if (len == k) {
                window.remove(nums[l]);
                l++;
            }

            r++;
        }

        return false;
    }
}