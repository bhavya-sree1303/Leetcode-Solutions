
import java.util.PriorityQueue;

class Solution {
    public int furthestBuilding(int[] heights, int bricks, int ladders) {

        PriorityQueue<Integer> pq = new PriorityQueue<>();

        for (int i = 0; i < heights.length - 1; i++) {

            int diff = heights[i + 1] - heights[i];

            // No bricks or ladders needed
            if (diff <= 0) {
                continue;
            }

            // Store the height difference
            pq.add(diff);

            // If we have more climbs than ladders,
            // use bricks for the smallest climb
            if (pq.size() > ladders) {
                bricks -= pq.poll();
            }

            // If bricks become negative, stop
            if (bricks < 0) {
                return i;
            }
        }

        return heights.length - 1;
    }
}
