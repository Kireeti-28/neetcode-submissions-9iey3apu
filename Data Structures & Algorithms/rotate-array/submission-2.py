class Solution:
    def rotate(self, nums: List[int], k: int) -> None:
        """
        Do not return anything, modify nums in-place instead.
        """
        n = len(nums)
        k = k % n

        for i in range(k):
            nums[k - i - 1], nums[n - 1 - i] = nums[n - 1 -i], nums[k - i - 1]
        