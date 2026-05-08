public class Solution {
    public int lengthOfLastWord(String s) {
        String[] words = s.split("\\s+");
        return words[words.length - 1].length();
    }

    public int lengthOfLastWord2(String s) {
        s = s.trim();

        int n = s.length();
        int i = n - 1;

        while (i >= 0) {
            if (s.charAt(i) == ' ')
                break;
            i--;
        }

        i++; // index 'i' last position in space " "
        return s.substring(i).length();
    }

    public int lengthOfLastWord3(String s) {
        s = s.trim();

        int idx = s.lastIndexOf(' ');

        return s.substring(++idx).length();
    }
}