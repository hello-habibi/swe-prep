public class Solution {
    public boolean repeatedSubstringPattern(String s) {
        int n = s.length();

        for (int i = n / 2; i >= 1; i--) {
            if (n % i == 0) {
                String substr = s.substring(0, i);

                int repeat = n / i;
                String newStr = "";
                while (repeat-- > 0) {
                    newStr += substr;
                }

                if (newStr.equals(s)) {
                    return true;
                }
            }
        }

        return false;
    }
}