
class Solution {
    public int minCostToMoveChips(int[] position) {

        int odd = 0;
        int even = 0;

        // Count odd and even positions
        for (int i = 0; i < position.length; i++) {

            if (position[i] % 2 == 0) {
                even++;
            } else {
                odd++;
            }
        }

        // Return the smaller count
        return Math.min(odd, even);
    }
}
