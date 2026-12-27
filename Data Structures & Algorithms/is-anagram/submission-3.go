func isAnagram(s string, t string) bool {
	if len(s) != len(t) {
		return false
	}

	freqMap := map[rune]int{}

	for _, ss := range s {
		freqMap[ss]++
	}

	for _, tt := range t {
		freqMap[tt]--
	}

	for _, v := range freqMap {
		if v != 0 {
			return false
		}
	}

	return true
}
