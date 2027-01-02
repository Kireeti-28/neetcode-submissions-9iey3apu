class Solution:
    def characterReplacement(self, s: str, k: int) -> int:
        n = len(s)
        mp = {}
        l = 0
        r = 0
        maxF = 0
        res = 0
        while r < n:
            mp[s[r]] = mp.get(s[r], 0) + 1
            if mp[s[r]] > maxF:
                maxF = mp[s[r]]

            while (r - l + 1) - maxF > k:
                mp[s[l]] -= 1
                if mp[s[l]] == 0:
                    del mp[s[l]]
                l += 1
            res = max(res, r - l + 1)
            r += 1
        return res
