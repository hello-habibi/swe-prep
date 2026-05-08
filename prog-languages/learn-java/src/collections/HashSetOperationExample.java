package collections;

import java.util.HashSet;

public class HashSetOperationExample {
    public static void main(String[] args) {
        // HashSet set operations
        // Union: addAll()
        // Intersection: retainAll()
        // Difference: removeAll()

        HashSet<Integer> hashSet1 = new HashSet<>();
        HashSet<Integer> hashSet2 = new HashSet<>();

        // hashSet 1
        hashSet1.add(1);
        hashSet1.add(2);
        hashSet1.add(3);

        // hashSet2

        hashSet2.add(3);
        hashSet2.add(4);
        hashSet2.add(5);

        HashSet<Integer> dummy = new HashSet<>(hashSet1);

        // union
        hashSet1.addAll(hashSet2);
        System.out.println(hashSet1); // union

        // intersection
        dummy.retainAll(hashSet2);
        System.out.println(dummy);

        // difference
        hashSet1.removeAll(hashSet2);
        System.out.println(hashSet1);

        // subset
        hashSet1.add(3);
        hashSet1.add(4);
        hashSet1.add(5);

        // containsAll(Collection c)
        System.out.println(hashSet1.containsAll(hashSet2)); // true
        System.out.println(hashSet1 == hashSet2);
    }
}
