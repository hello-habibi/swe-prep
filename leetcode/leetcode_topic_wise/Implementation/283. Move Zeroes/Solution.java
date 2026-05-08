public class Solution {
    void moveZeroes(int[] nums) {
        int idx = 0;

        // [1,3,12,0,0]
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != 0) {
                int temp = nums[i];

                nums[i] = 0;

                nums[idx++] = temp;
            }
        }
    }
}
