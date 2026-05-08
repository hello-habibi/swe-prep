public class Solution {
    public boolean isMonotonic(int[] nums) {
        int n = nums.length;
        if (n == 1) return true;

        int up = 0;
        int down = 0;

        for (int i = 0; i < n - 1; i++) {
            if (nums[i] < nums[i + 1]) up++;
            else if (nums[i] > nums[i + 1]) down++;
        }        

        return up > 0 && down > 0 ? false : true;
    }
}