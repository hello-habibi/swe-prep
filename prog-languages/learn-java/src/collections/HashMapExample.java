package collections;

import java.util.HashMap;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.Map;

public class HashMapExample {
    public static void main(String[] args) {
        // HashMap map = new HashMap();
        HashMap<String, Integer> mp = new HashMap<>();

        /*
            map.put(1, "nahid");
            map.put("Nahid", 1);

            System.out.println(map);
        */

        mp.put("A", 100);
        mp.put("B", 110);
        mp.put("C", 120);
        mp.put("D", 130);
        mp.put("E", 150);

        System.out.println(mp);
        System.out.println(mp.get("B"));

        System.out.println(mp.get("X")); // null
        int value = mp.remove("C");
        System.out.println(mp + " " + value);
        // value = mp.remove("X");            // NullPointerException
        // System.out.println(mp + " " + value);

        if (mp.containsKey("X")) {
            System.out.println(mp.get("X"));
        } else {
            System.out.println("Key is not found...");
        }

        if (mp.containsValue(124)) {
            System.out.println("Value is found");
        } else {
            System.out.println("value is not found...");
        }

        System.out.println(mp.isEmpty());
        System.out.println(mp.keySet());
        System.out.println(mp.values());
        System.out.println(mp.entrySet());

        for (Map.Entry entry : mp.entrySet()) {
            System.out.println(entry.getKey() + " " + entry.getValue());
        }

        /* *********** Special Focus *******************/
        Iterator it = mp.entrySet().iterator();

        while(it.hasNext()) {
            Map.Entry entry = (Map.Entry)it.next();
            System.out.println(entry.getKey() + " " + entry.getValue());
        }
        /* *********** Special Focus *******************/
    }
}
