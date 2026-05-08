public class Solution {
    public double average(int[] salary) {
        int mx = 0;
        int mn = Integer.MAX_VALUE;

        double total = 0;
        for (int i = 0; i < salary.length; i++) {
            total += salary[i];
            mn = mn > salary[i] ? salary[i] : mn;
            mx = mx < salary[i] ? salary[i] : mx;
        }

        return (total - mn - mx) / (salary.length - 2);
    }
}