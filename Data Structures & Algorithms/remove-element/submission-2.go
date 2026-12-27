func removeElement(nums []int, val int) int {
	ptr := 0

	for i := 0; i < len(nums); i++ {
		if nums[i] == val {
			// swap
			tmp := nums[i]
			nums[i] = nums[ptr]
			nums[ptr] = tmp
			ptr++
		}
	}

	return ptr
}
