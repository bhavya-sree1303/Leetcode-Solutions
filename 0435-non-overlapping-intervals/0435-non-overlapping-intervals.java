
import java.util.Arrays;

class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {

        // Sort intervals based on ending time
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[1], b[1]));

        int count = 0;
        int end = intervals[0][1];

        // Check remaining intervals
        for (int i = 1; i < intervals.length; i++) {

            // If intervals overlap
            if (intervals[i][0] < end) {
                count++;
            } 
            else {
                // Update ending time
                end = intervals[i][1];
            }
        }

        return count;
    }
}
