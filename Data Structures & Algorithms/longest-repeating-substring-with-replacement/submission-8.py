class Solution:
    def characterReplacement(self, s: str, k: int) -> int:
        n = len(s)
        mp = {}
        l = 0
        r = 0

        res = 0

        while r < n:
            if s[r] in mp:
                mp[s[r]] += 1
            else:
                mp[s[r]] = 1

            maxF = max(mp.values())

            while (r - l + 1) - maxF > k:
                mp[s[l]] -= 1
                if mp[s[l]] == 0:
                    del mp[s[l]]
                l += 1
            
            res = max(res, r - l + 1)
            r += 1
        
        return res
