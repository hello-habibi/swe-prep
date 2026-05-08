package collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CollectionsMethods {
    public static void main(String[] args) {
        ArrayList list = new ArrayList();

        // adding elements
        list.add("Nahid");
        list.add(12);
        list.add(1997);
        list.add("CSE");
        list.add(161.5);

        System.out.println("--------- Print list --------------");
        System.out.println(list); // [Nahid, 12, 1997, CSE, 161.5]

        // Collections.sort(list);
        System.out.println(list); // heterogeneous data connot be handle by

        /**** so we need to work with homogeneous data with type safety ******/
        list.clear();
        list.add("Nahid");
        list.add("Mahin");


        System.out.println("--------- Print list --------------");
        Collections.addAll(list, "Karim", "Bepul", "Sohan");
        System.out.println(list);

        System.out.println("--------- sort list --------------");
        // sort
        Collections.sort(list);  // default ascending order
        System.out.println(list);

        // first shuffle it then sort in reverse order
        System.out.println("--------- shuffle list --------------");
        Collections.shuffle(list);
        System.out.println(list);

        // sort in reverse order
        System.out.println("--------- sort in reverse order --------------");
        Collections.sort(list, Collections.reverseOrder());
        System.out.println(list);

        System.out.println("---------find max --------------");
        // max
        String mx = (String) Collections.max(list);
        System.out.println(mx);

        // min
        System.out.println("--------- find min --------------");
        System.out.println(Collections.min(list));

        // reverse
        System.out.println("--------- reverse --------------");
        Collections.reverse(list);
        System.out.println(list);

        // binary search
        System.out.println("--------- binarySearch --------------");
        System.out.println(Collections.binarySearch(list, "Nahid")); // 3

        // swap
        System.out.println("--------- Swap elements --------------");
        System.out.println(list);
        Collections.swap(list, 0, 1);
        System.out.println(list);
    }
}
