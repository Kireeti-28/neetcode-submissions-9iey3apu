func maxProfit(prices []int) int {
	minPrice := prices[0]
	maxProfit := 0

	for _, price := range prices {
		curProfit := price - minPrice
		if price < minPrice {
			minPrice = price
		}

		if curProfit > maxProfit {
			maxProfit = curProfit
		}
	}

	return maxProfit
}
