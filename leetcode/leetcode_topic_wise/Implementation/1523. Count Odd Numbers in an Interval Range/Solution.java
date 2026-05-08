public class Solution {
    public int countOdds(int low, int high) {
        // 3 5 7
        // (7 - 3) / 2 => 2
        // then if low & 1 > 0 or high & 1 > 0 the counter++; 

        int count = (high - low) / 2;
        if ((low & 1) > 0 || (high & 1) > 0) count++;

        return count;
    }
}