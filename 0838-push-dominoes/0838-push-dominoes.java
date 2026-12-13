
class Solution {
    public String pushDominoes(String dominoes) {

        String s = "L" + dominoes + "R";

        char[] arr = s.toCharArray();

        int prev = 0;

        for (int curr = 1; curr < arr.length; curr++) {

            if (arr[curr] == '.')
                continue;

            if (arr[prev] == arr[curr]) {

                // Same direction
                for (int i = prev + 1; i < curr; i++) {
                    arr[i] = arr[curr];
                }

            }

            else if (arr[prev] == 'R' && arr[curr] == 'L') {

                // Opposite directions
                int left = prev + 1;
                int right = curr - 1;

                while (left < right) {
                    arr[left] = 'R';
                    arr[right] = 'L';

                    left++;
                    right--;
                }
            }

            prev = curr;
        }

        return new String(arr, 1, arr.length - 2);
    }
}
