class Solution:
    def trap(self, height: List[int]) -> int:
        n = len(height)
        ans = [0 for _ in range(n)]

        prefix_max = [0 for _ in range(n)]
        for i in range(1, n):
            prefix_max[i] = max(height[i - 1], prefix_max[i - 1])
        
        # print(prefix_max)

        suffix_max = [0 for _ in range(n)]
        for i in range(n - 2, -1, -1):
            suffix_max[i] = max(height[i + 1], suffix_max[i + 1])
        
        # print(suffix_max)

        for i in range(1, n - 1):
            left = prefix_max[i]
            right = suffix_max[i]

            ans[i] = max(min(left, right) - height[i], 0)

        # print(ans)
        return sum(ans)