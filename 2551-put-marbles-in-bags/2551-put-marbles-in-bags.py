
class Solution(object):
    def putMarbles(self, weights, k):
        pairs = []

        for i in range(len(weights) - 1):
            pairs.append(weights[i] + weights[i + 1])

        pairs.sort()

        ans = 0

        for i in range(k - 1):
            ans += pairs[len(pairs) - 1 - i] - pairs[i]

        return ans
