public class Solution {
    public int calPoints(String[] operations) {
        ArrayList<Integer> records = new ArrayList<>();

        for (String op : operations) {
            if (op.equals("+")) {
                int lastOne = records.get(records.size() - 1);
                int lastTwo = records.get(records.size() - 2);

                records.add(lastOne + lastTwo);
            } else if (op.equals("D")) {
                int lastOne = records.get(records.size() - 1);
                records.add(lastOne * 2);
            } else if (op.equals("C")) {
                records.remove(records.size() - 1);
            } else {
                records.add(Integer.parseInt(op));
            }
        }

        int total = 0;
        for (int num : records) {
            total += num;
        }

        return total;
    }

    /**
     * Using Stack -> push(), pop(), peek(), empty()
     * 
     * @param operations
     * @return total
     */
    public int calPoints_2(String[] operations) {
        Stack<Integer> stack = new Stack<>();

        for (String s : operations) {
            if (s.equals("+")) {
                int lastOne = stack.pop();
                int lastTwo = stack.peek();

                stack.push(lastOne);
                stack.push(lastOne + lastTwo);
            } else if (s.equals("D")) {
                stack.push(stack.peek() * 2);
            } else if (s.equals("C")) {
                stack.pop();
            } else {
                stack.push(Integer.parseInt(s));
            }
        }

        int total = 0;
        while (!stack.empty()) {
            total += stack.pop();
        }

        return total;
    }
}