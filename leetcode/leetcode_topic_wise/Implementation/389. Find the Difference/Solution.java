public class Solution {
    public char findTheDifference(String s, String t) {
        int[] f = new int[26];
        
        int n = s.length();
        for (int i = 0; i < n; i++) {
            f[s.charAt(i) - 'a'] += 1;
            f[t.charAt(i) - 'a'] -= 1;
        }

        f[t.charAt(n) - 'a'] -= 1;

        char ch='a';
        for (int i = 0; i < 26; i++) {
            if (f[i] < 0) {
                ch += i;
                break;
            }
        }

        return ch;
    }
}