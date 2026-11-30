
import java.util.Arrays;

class Solution {
    public int maximumUnits(int[][] boxTypes, int truckSize) {

        // Sort based on units per box in descending order
        Arrays.sort(boxTypes, (a, b) -> b[1] - a[1]);

        int totalUnits = 0;

        // Pick boxes starting from highest units
        for (int i = 0; i < boxTypes.length; i++) {

            int boxes = boxTypes[i][0];
            int units = boxTypes[i][1];

            // Find how many boxes can be loaded
            int take = Math.min(boxes, truckSize);

            // Calculate total units
            totalUnits += take * units;

            // Reduce available truck capacity
            truckSize -= take;

            // Truck is full
            if (truckSize == 0) {
                break;
            }
        }

        return totalUnits;
    }
}
