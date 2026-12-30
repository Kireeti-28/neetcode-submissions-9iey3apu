class Solution:
    def threeSum(self, nums: List[int]) -> List[List[int]]:
        res = []
        nums.sort()

        for i in range(len(nums) - 2):
            if i > 0 and nums[i] == nums[i - 1]:
                continue

            want = -1 * nums[i]

            j = i + 1
            k = len(nums) - 1

            while (j < k):
                got  = nums[j] + nums[k]

                if got == want:
                    res.append([nums[i], nums[j], nums[k]])

                    while j + 1 < len(nums) and nums[j + 1] == nums[j]:
                        j += 1

                    while k - 1 > -1 and nums[k] == nums[k - 1]:
                        k -= 1 
                    
                    j += 1
                    k -= 1

                elif got < want:
                    j += 1
                else:
                    k -= 1

        return res