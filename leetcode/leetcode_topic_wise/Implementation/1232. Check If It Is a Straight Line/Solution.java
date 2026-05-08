public class Solution {
    public boolean checkStraightLine(int[][] c) {
        Arrays.sort(c, Comparator.comparingInt((int[] a) -> a[0]).thenComparingInt(a -> a[1]));

        double x1 = c[0][0], y1 = c[0][1], x2 = c[1][0], y2 = c[1][1];

        double slope = 1.0 * (y2 - y1) / (x2 - x1);
        for (int i = 1; i < c.length - 1; i++) {
            x1 = c[i][0];
            y1 = c[i][1];
            x2 = c[i+1][0];
            y2 = c[i+1][1];

            if (1.0 * (y2-y1) / (x2-x1) != slope) {
                return false;
            }
        }    

        return true;
    }
}