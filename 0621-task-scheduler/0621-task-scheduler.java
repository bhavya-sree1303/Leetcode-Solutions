
class Solution {
    public int leastInterval(char[] tasks, int n) {

        int[] count = new int[26];

        // Count frequency of each task
        for (char task : tasks) {
            count[task - 'A']++;
        }

        // Find maximum frequency
        int max = 0;

        for (int i = 0; i < 26; i++) {
            if (count[i] > max) {
                max = count[i];
            }
        }

        // Count how many tasks have maximum frequency
        int maxCount = 0;

        for (int i = 0; i < 26; i++) {
            if (count[i] == max) {
                maxCount++;
            }
        }

        // Calculate minimum intervals
        int result = (max - 1) * (n + 1) + maxCount;

        // Return maximum of formula and total tasks
        return Math.max(result, tasks.length);
    }
}
