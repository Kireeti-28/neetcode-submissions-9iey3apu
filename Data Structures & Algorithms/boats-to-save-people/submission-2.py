class Solution:
    def numRescueBoats(self, people: List[int], limit: int) -> int:
        people.sort()

        boats = 0

        l = 0
        r = len(people) - 1

        while l <= r:
            if limit - (people[r] + people[l]) >= 0:
                l += 1
            
            boats += 1
            r -= 1
        
        return boats
