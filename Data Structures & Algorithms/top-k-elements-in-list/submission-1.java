class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> freqMap = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            int cur = freqMap.getOrDefault(nums[i], 0);
            freqMap.put(nums[i], cur + 1);
        }

        List<Integer>[] bucket = new ArrayList[nums.length + 1];
        for (int i = 0; i < bucket.length; i++) {
            bucket[i] = new ArrayList<>();
        }
        
        for (Map.Entry<Integer, Integer> entry: freqMap.entrySet()){
            bucket[entry.getValue()].add(entry.getKey());
        }

        int[] ans = new int[k];
        int index = 0;

        for (int i = bucket.length - 1; i > 0 && index < k; i--) {
            for (Integer cur: bucket[i]) {
                ans[index++] = cur;
                if (index == k) return ans;
            }
        }

        return ans;

        /*
        var freqMap = Arrays.stream(nums).boxed().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

        var orderedFreqMap = freqMap.entrySet().stream().sorted(Map.Entry.<Integer, Long>comparingByValue().reversed()).collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue, (n, o) -> n, LinkedHashMap::new));

        return orderedFreqMap.keySet().stream().limit(k).mapToInt(Integer::intValue).toArray();
        */
    }
}
