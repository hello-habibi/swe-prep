package collections;

import java.util.Stack;

public class StackExample {
    public static void main(String[] args) {
        /**
         * Methods:
         * push (Object o)
         * pop()
         * peek()
         * empty()
         * search (Object o) -> return offset (top = 0, bottom = n)
         *      if it finds return offset else return -1;
         */

        // *********** Demo - 1 ************
        Stack s = new Stack();

        s.push(10);
        s.push("abc");
        s.push(true);
        s.push(new StringBuffer("ABC"));

        System.out.println(s.size()); // 4
        System.out.println(s.empty()); // false

        StringBuffer sb = (StringBuffer) s.pop();  // return an Object (top Object is StringBuffer)
        System.out.println(sb);

        System.out.println(s.size());
        System.out.println(s.peek());

        int offset = s.search(true);
        System.out.println(offset); // 1
        offset = s.search(10);
        System.out.println(offset); // 3
        offset = s.search("dummy");
        System.out.println(offset); // -1


        // ******* Until now, we see several stack methods *******,
        // But what is the problem here...??,
        // we can push any type of data… to solve this issue we use
        // Stack<Integer> s = new Stack<>() generic class

        Stack<Integer> st = new Stack<>();

        st.push(1);
        st.push(2);
        // st.push(10.9); // cannot push
        st.push(3);
        st.push(4);
        st.push(5);

        /*
          |    5    | (1 - offset)
          |    4    | (2 - offset)
          |    3    | (3 - offset)
          |    2    | (4 - offset)
          |    1    | (5 - offset)
          |_________|
        * */

        System.out.println(st.search(1)); // 5
        System.out.println(st.search(2)); // 4
        System.out.println(st.search(3)); // 3
        System.out.println(st.search(4)); // 2
        System.out.println(st.search(5)); // 1
        System.out.println(st.search(6)); // -1

        while (!st.empty()) {
            int item = st.peek();
            System.out.println(item);

            st.pop();

            // or
            // System.out.println(st.pop());
        }
    }
}
