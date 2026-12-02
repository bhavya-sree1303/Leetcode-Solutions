
class Solution {
    public boolean canPlaceFlowers(int[] flowerbed, int n) {

        for (int i = 0; i < flowerbed.length; i++) {

            // Check whether current plot is empty
            if (flowerbed[i] == 0) {

                // Check left and right plots
                boolean leftEmpty = (i == 0 || flowerbed[i - 1] == 0);
                boolean rightEmpty = (i == flowerbed.length - 1 || flowerbed[i + 1] == 0);

                // Plant flower if both sides are empty
                if (leftEmpty && rightEmpty) {

                    flowerbed[i] = 1;
                    n--;

                }
            }

            // If all flowers are planted
            if (n <= 0) {
                return true;
            }
        }

        return false;
    }
}
