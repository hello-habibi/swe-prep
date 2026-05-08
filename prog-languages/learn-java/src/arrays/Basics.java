package arrays;

import java.io.Serializable;

class Basics {
    public static void printArray(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static int findMin(int[] arr) {
        // by default zero is return
        // we assume array contains only positive and negative number not zero
        if (arr == null || arr.length == 0) return 0;

        int mn = Integer.MAX_VALUE;
        for (int i = 0; i < arr.length; i++) {
            mn = mn > arr[i] ? arr[i] : mn;
        }

        return mn;
    }

    public static void modifyArrayInPlace(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            arr[i] += i;
        }
    }

    public static int[] range(int[] array, int lower, int upper) {
        if (array == null || array.length == 0 || lower < 0 || upper > array.length) {
            return null;
        }

        int[] a = new int[upper - lower];

        for (int i = lower; i < upper; i++) {
            a[i] = array[i];
        }

        return a;
    }

    public static void main(String[] args) {
        // declare and allocate memory
        int[] numbers = new int[3]; // create 3 fixed sized number array

        // initialize the array
        numbers[0] = 10;
        numbers[1] = 15;
        numbers[2] = 20;
        // numbers[3] = 25;  // ArrayIndexOutOfBounds Exception

        // printout
        printArray(numbers);

        int a[] = {33, 3, 4, 5}; //declaration, instantiation and initialization
        // using for-each loop
        for (int i : a) System.out.print(i + " ");
        System.out.println();

        // what it is not worked...!
        // java array object is pass-by-value...
        modifyArrayInPlace(a);      // 33 3 4 5
        printArray(a);              // 33 4 6 8

        System.out.println(numbers instanceof Serializable);  // true
        System.out.println(numbers instanceof Cloneable);     // true

        // findMinimum
        System.out.println(findMin(a));

        // anonymous array
        printArray(new int[]{10, 22, 44, 66});//passing anonymous array to method

        /* multidimensional array */
        int[] twoD[] = new int[2][5];

        int matrix[][] = new int[3][];
        matrix[0] = new int[3];
        matrix[1] = new int[4];
        matrix[2] = new int[2];

        //initializing a jagged array
        int count = 0;
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                matrix[i][j] = count++;
            }
        }

        // get class name of the array
        Class c = matrix.getClass();
        String name = c.getName();

        System.out.println(name);  // I


    }
}
