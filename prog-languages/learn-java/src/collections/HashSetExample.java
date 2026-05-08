package collections;

import java.util.HashSet;
import java.util.Iterator;

public class HashSetExample {
    public static void main(String[] args) {
        // Set(I) -> no duplicates, and insertion order not preserved
        // |_ HashSet
        // |_ LinkedHashSet

        // HashSet
        // Internally HashSet using HashCode to store/inserting elements.
        // no index concept
        // heterogeneous data is support
        // null also supported (but only one)

        // initial size(16)

        HashSet hashSet = new HashSet<>();

        /*
         HashSet hashSetWithInitialCapacity = new HashSet<>(100);
         HashSet hashSetWithInitialCapacityAndLoadFactor = new HashSet(100, 0.80f);
         HashSet<Integer> numbers = new HashSet<>();
        */

        // add(Object o)
        // addAll(Collection c)

        hashSet.add(10);
        hashSet.add(true);
        hashSet.add(null);
        hashSet.add("Nahid");
        hashSet.add(23.3);
        hashSet.add('x');

        System.out.println(hashSet);

        HashSet hashSet1 = new HashSet();
        hashSet1.add("Nahid");
        hashSet1.add("23.3");
        hashSet1.add(23.3);
        hashSet1.add(false);

        System.out.println(hashSet1);

        hashSet.addAll(hashSet1);
        System.out.println(hashSet); // no duplicates

        // remove(Object o)
        hashSet.remove(null);
        System.out.println(hashSet);
        // remove(Collection c)
        hashSet.removeAll(hashSet1);
        System.out.println(hashSet1);
        System.out.println(hashSet);

        // contains(Object o)
        boolean out = hashSet.contains(10);
        System.out.println("Contains: " + out);
        // containsAll(Collection c)
        System.out.println(hashSet.containsAll(hashSet1)); // true

        // size()
        System.out.println(hashSet.size());
        System.out.println(hashSet1.size());
        // clear()
        hashSet.clear();
        // isEmpty()
        System.out.println(hashSet.isEmpty());
        System.out.println(hashSet1);
        System.out.println(hashSet1.isEmpty());

        for (Object o : hashSet1) {
            System.out.print(o + " ");
        }
        System.out.println();

        Iterator it = hashSet1.iterator();
        while (it.hasNext()) {
            System.out.print(it.next() + " ");
        }
        System.out.println();

        // no sorting, shuffling is possible directly
    }
}
