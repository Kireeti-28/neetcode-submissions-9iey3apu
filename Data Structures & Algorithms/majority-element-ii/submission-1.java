class Solution {
    public List<Integer> majorityElement(int[] nums) {
        int N = nums.length;
        Map<Integer, Integer> freqMp = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            freqMp.put(nums[i], freqMp.getOrDefault(nums[i], 0) + 1);
        }

        List<Integer> res = new ArrayList<>();

        for(Map.Entry<Integer, Integer> entry: freqMp.entrySet()) {
            int num = entry.getKey();
            int numFreq = entry.getValue();

            if (numFreq > N/3) {
                res.add(num);
            }
        }

        return res;
    }
}