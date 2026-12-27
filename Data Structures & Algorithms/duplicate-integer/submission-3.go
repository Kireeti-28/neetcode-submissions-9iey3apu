func hasDuplicate(nums []int) bool {
	mp := map[int]int{}

	for _, num := range nums {
		if _, ok := mp[num]; ok {
			return true;
		}

		mp[num] = i
	}

	return false
}
