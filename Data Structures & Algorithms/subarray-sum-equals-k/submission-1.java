class Solution {
    public int subarraySum(int[] nums, int k) {
        Map<Integer, Integer> prefixMap = new HashMap<>();
        prefixMap.put(0, 1);
        
        int cnt = 0;
        int sumi = 0;

        for (int i = 0; i < nums.length; i++) {
            sumi += nums[i];
            if (prefixMap.containsKey(sumi - k)) {
                cnt += prefixMap.get(sumi - k);
            }

            prefixMap.put(sumi, prefixMap.getOrDefault(sumi, 0) + 1);
        }

        return cnt;
    }
}