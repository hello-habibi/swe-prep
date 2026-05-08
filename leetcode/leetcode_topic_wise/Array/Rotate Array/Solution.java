class Solution {   
    void reversePartially(int[] nums, int start, int end) {
        while (start < end) {
            int temp = nums[start];
            nums[start] = nums[end];
            nums[end] = temp;
            
            start++;
            end--;
        }
    }
    public void rotate(int[] nums, int k) {
        // nums = [-1,-100,3,99], k = 2
        // [3,99,-1,-100]
        
        // nums = [1,2,3,4,5,6,7], k = 3
        // [5,6,7,1,2,3,4]
        
        k %= nums.length;
        
        // reverse 0 - k-1
        // reverse k - length
        // reverse 0-length
    
        reversePartially(nums, 0, nums.length - k - 1);
        reversePartially(nums, nums.length - k, nums.length - 1);
        reversePartially(nums, 0, nums.length - 1);
    }
}