class Solution:
    def trap(self, height: List[int]) -> int:
        n = len(height)
        ans = [0 for _ in range(n)]

        for i in range(1, n - 1):
            left = 0
            right = 0

            for l in range(0, i):
                left = max(left, height[l])
            
            for r in range(i + 1, n):
                right = max(right, height[r])

            # print(i, left, right)
            ans[i] = max(min(left, right) - height[i], 0)

        # print(ans)
        return sum(ans)