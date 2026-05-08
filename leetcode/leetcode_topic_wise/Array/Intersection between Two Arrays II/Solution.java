import java.util.*;

class Solution {
    public int[] intersect(int[] nums1, int[] nums2) {
        HashMap<Integer, Integer> map = new HashMap<>();
        
        for (int num : nums1) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }
        
        ArrayList<Integer> temp = new ArrayList<>();
        
        for (int num : nums2) {
            if (map.get(num) != null && map.get(num) > 0) {
                temp.add(num);
                
                map.put(num, map.get(num) - 1);
            }
        }
        
        int[] ans = new int[temp.size()];
        for (int i = 0; i < temp.size(); i++) {
            ans[i] = temp.get(i);
        }
        
        return ans;
    }
}