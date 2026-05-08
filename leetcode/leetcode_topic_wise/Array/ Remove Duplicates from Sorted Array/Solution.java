public class Solution {
    public int removeDuplicates(int[] nums) {
        int num = nums[0];
        
        int idx = 1;
        for (int i = 1; i < nums.length; i++) {
            if (num != nums[i]) {
                nums[idx++] = nums[i];
                num = nums[i];
            }
        }
        
        return idx;
    }
}