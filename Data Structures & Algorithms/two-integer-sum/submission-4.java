class Solution {
    public int[] twoSum(int[] nums, int target) {
        // int[] ans = new int[2];

        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                int got = nums[i] + nums[j];

                if (got == target) {
                    return new int[]{i, j};
                }
            }
        }

        return new int[]{-1, -1};
    }
}
