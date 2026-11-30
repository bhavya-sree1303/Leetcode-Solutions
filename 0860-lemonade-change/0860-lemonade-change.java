
class Solution {
    public boolean lemonadeChange(int[] bills) {

        int five = 0;
        int ten = 0;

        for (int i = 0; i < bills.length; i++) {

            // Customer gives $5
            if (bills[i] == 5) {
                five++;
            }

            // Customer gives $10
            else if (bills[i] == 10) {

                if (five > 0) {
                    five--;
                    ten++;
                } 
                else {
                    return false;
                }
            }

            // Customer gives $20
            else {

                // Prefer giving $10 + $5
                if (ten > 0 && five > 0) {
                    ten--;
                    five--;
                }

                // Otherwise give three $5 bills
                else if (five >= 3) {
                    five -= 3;
                }

                else {
                    return false;
                }
            }
        }

        return true;
    }
}
