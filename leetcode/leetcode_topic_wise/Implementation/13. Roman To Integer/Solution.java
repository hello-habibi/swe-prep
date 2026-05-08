public class Solution {
    public int romanToInt(String s) {
        Map<Character, Integer> mp = new HashMap<>();

        mp.put('I', 1);
        mp.put('V', 5);
        mp.put('X', 10);
        mp.put('L', 50);
        mp.put('C', 100);
        mp.put('D', 500);
        mp.put('M', 1000);

        int n = s.length();
        int total = 0;
        for (int i = n - 1; i >= 0; i--) {
            if (i > 0 && mp.get(s.charAt(i)) > mp.get(s.charAt(i-1))) {
                total += mp.get(s.charAt(i)) - mp.get(s.charAt(i-1));
                i--;
            } else {
                total += mp.get(s.charAt(i));
            }
        }

        return total;
    }
}