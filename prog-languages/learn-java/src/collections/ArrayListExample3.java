package collections;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class ArrayListExample3 {
    public static void main(String[] args) {
        String[] names = {"Rahim", "Karim", "Bepul"};

        for (String s : names) {
            System.out.println(s);
        }

        /* converting an array into ArrayList */
        ArrayList _names = new ArrayList(Arrays.asList(names));
        System.out.println(_names);
        _names.sort(Collections.reverseOrder());
        System.out.println(_names);
    }
}
