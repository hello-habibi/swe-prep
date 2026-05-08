public class Solution {
    public boolean lemonadeChange(int[] bills) {
        int five = 0;
        int ten  = 0;
        for (int i = 0; i < bills.length; i++) {
            System.out.println(ten + " " + five);

            if (bills[i] == 5) {
                five++;
            } else if (bills[i] == 10) {
                ten++;
                five--;

                if (five < 0) return false;
            } else if (bills[i] == 20) {
                if (ten > 0) {
                    ten--;

                    if (five > 0) {
                        five--;
                    } else {
                        return false;
                    }
                } else if (five > 0) {
                    five -= 3;

                    if (five < 0) return false;
                } else {
                    return false;
                }
            }

        }

        return true;
    }
}