package Array;

import java.util.*;

public class Solution {
    public int countPairs(List<Integer> nums, int target) {
        Collections.sort(nums);

        int counter = 0;
        for (int i = 0; i < nums.size(); i++) {
            for (int j = i + 1; j < nums.size(); j++) {
                if (nums.get(i) + nums.get(j) < target) {
                    counter++;
                } else {
                    break;
                }
            }
        }

        return counter;
    }

    public int countPairsOptimize(List<Integer> nums, int target) {
        Collections.sort(nums);
        
        if (nums.get(0) >= target) return 0;

        int counter = 0;
        int left = 0;
        int right = nums.size() - 1;

        // using two pointers....
        // [-1, 1, 1, 2, 3]
        while (left < right) {
            if (nums.get(left) + nums.get(right) < target) {
                counter += (right - left);
                left++;
            } else {
                right--;
            }
        }

        return counter;
    }
}