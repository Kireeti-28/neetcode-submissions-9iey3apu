class Solution:

    def encode(self, strs: List[str]) -> str:
        encoded_str = ""
        for s in strs:
            n = len(s)
            encoded_str += f"{n}#{s}"
        
        return encoded_str

    def decode(self, s: str) -> List[str]:
        strs = []
        l = 0
        r = len(s)

        while l < r:
            ss = s[l:r]
            # print(ss)
            idx = ss.find('#')
            if idx == -1:
                return strs
            
            n = int(ss[:idx])
            word = ss[idx + 1: idx + 1 + n]
            l += idx + n + 1
            strs.append(word)
            # print(n, word, l)

        return strs