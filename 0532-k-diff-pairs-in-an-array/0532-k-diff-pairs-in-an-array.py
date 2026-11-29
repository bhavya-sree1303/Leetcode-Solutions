
class Solution(object):
    def findPairs(self, nums, k):
        if k < 0:
            return 0

        seen = set()
        pairs = set()

        for num in nums:
            if num - k in seen:
                pairs.add(num - k)

            if num + k in seen:
                pairs.add(num)

            seen.add(num)

        return len(pairs)
