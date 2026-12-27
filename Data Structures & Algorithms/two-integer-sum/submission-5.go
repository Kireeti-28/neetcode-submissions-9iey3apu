func twoSum(nums []int, target int) []int {
	fallback := []int{-1, -1}

	mp := make(map[int]int, len(nums))

	for idx, num := range nums {
		compliment := target - num
		if jdx, ok := mp[compliment]; ok {
			return []int{jdx, idx}
		}

		mp[num] = idx
	}

	return fallback
}
