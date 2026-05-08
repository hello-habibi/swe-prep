public class Solution {
    public boolean judgeCircle(String moves) {
        int updown = 0;
        int leftright = 0;

        for (int i = 0; i < moves.length(); i++) {
            if (moves.charAt(i) == 'U') {
                updown++;
            } else  if (moves.charAt(i) == 'D') {
                updown--;
            } else if (moves.charAt(i) == 'L') {
                leftright++;
            } else if (moves.charAt(i) == 'R') {
                leftright--;
            }
        }

        return leftright == 0 && updown == 0 ? true : false;
    }
}