class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] prefixProds = new int[nums.length];
        Arrays.fill(prefixProds, 1);
        for (int i = 1; i < nums.length; i++) {
            prefixProds[i] = prefixProds[i - 1] * nums[i - 1];
        }
        // System.out.println(Arrays.toString(prefixProds));

        int[] suffixProds = new int[nums.length];
        Arrays.fill(suffixProds, 1);
        for (int i = nums.length - 2; i > -1; i--) {
            suffixProds[i] = suffixProds[i + 1] * nums[i + 1];
        }
        // System.out.println(Arrays.toString(suffixProds));

        int[] res = new int[nums.length];
        for (int i = 0; i < res.length; i++) {
            res[i] = prefixProds[i] * suffixProds[i];
        }

        return res;
    }
}  
