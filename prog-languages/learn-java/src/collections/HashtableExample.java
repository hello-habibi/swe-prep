package collections;

import java.util.Hashtable;

public class HashtableExample {
    public static void main(String[] args) {
        Hashtable<Integer, String> hashtable = new Hashtable<>();
        hashtable.put(1, "Nahid");
        // hashtable.put(null, "Dummy"); // null pointer exception
        // hashtable.put(2, null);       // NullPointerException
        System.out.println(hashtable);

        // Rest is are same
    }
}
