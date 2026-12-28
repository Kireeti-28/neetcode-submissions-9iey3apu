class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        var freqMap = Arrays.stream(nums).boxed().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

        var orderedFreqMap = freqMap.entrySet().stream().sorted(Map.Entry.<Integer, Long>comparingByValue().reversed()).collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue, (n, o) -> n, LinkedHashMap::new));

        return orderedFreqMap.keySet().stream().limit(k).mapToInt(Integer::intValue).toArray();
    }
}
