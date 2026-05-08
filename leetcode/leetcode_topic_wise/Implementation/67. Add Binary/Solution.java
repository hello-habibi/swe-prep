public class Solution {
    public String addBinary(String a, String b) {
        int i = a.length() - 1;
        int j = b.length() - 1;
        int carry = 0;

        String ans = "";
        while (i >= 0 || j >= 0 || carry != 0) {
            if (i >= 0) {
                carry += a.charAt(i--) - '0';
            }

            if (j >= 0) {
                carry += b.charAt(j--) - '0';
            }

            System.out.println(carry + " " + ans);

            ans = (carry % 2) + ans;
            carry /= 2;
        }

        return ans;
    }
}