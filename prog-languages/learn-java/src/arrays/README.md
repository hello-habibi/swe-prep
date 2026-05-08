# Java Arrays

Normally, an array is a collection of similar type of elements which has contiguous memory location.

Java array is an object which contains elements of a similar data type. Additionally, The elements of an array are stored in a contiguous memory location. It is a data structure where we store similar elements. We can store only a fixed set of elements in a Java array.

![images](./../images/array.gif)

### Create and Initialize the Array

```java
// declare and allocate memory
int[] numbers = new int[3]; // create 3 fixed sized number array

// initialize the array
numbers[0] = 10;
numbers[1] = 15;
numbers[2] = 20;
// numbers[3] = 25;  // ArrayIndexOutOfBounds Exception
```

Another way,

```java
int a[] = {33, 3, 4, 5}; //declaration, instantiation and initialization
```

### Iterate over the Array

Using for loop & `arr.length` attributes.

```java
public static void printArray(int[] arr) {
    for (int i = 0; i < arr.length; i++) {
        System.out.print(arr[i] + " ");
    }
    System.out.println();
}
```

Using for-each loop

```java
for (int ar : arr){
    System.out.println(ar);
}
```

n Java, array is an object of a dynamically generated class. Java array inherits the Object class, and implements the Serializable as well as Cloneable interfaces.

```java
System.out.println(numbers instanceof Serializable);  // true
System.out.println(numbers instanceof Cloneable);     // true
```

Finally Java gives us **Random Access**, **Code Optimization** and one disadvantage **fixed sized**.

### Pass-by-value(Array ref)

```java
public static void modifyArrayInPlace(int[] arr) {
    for (int i = 0; i < arr.length; i++) {
        arr[i] += i;
    }
}

int[] arr = {10, 22, 44, 66});
printArray(arr); // {10, 22, 44, 66}
modifyArrayInPlace(arr);
printArray(arr); // {10, 23, 46, 69}
```

### Find the minimum

```java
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
```

### Anonymous Array

```java
// passing anonymous array to method
printArray(new int[]{10,22,44,66});
```

### Return an array from function

```java
public static int[] range(int[] array, int lower, int upper) {
    if (array == null || array.length == 0 || lower < 0 || upper > array.length) {
        return null;
    }

    // Range: [lower, upper)
    int[] a = new int[upper - lower];
    for (int i = lower; i < upper; i++) {
        a[i] = array[i];
    }
    return a;
}
```

### Multidimensional Array

```java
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
```

### Array Clone

```java
public class ArrayClone {
    public static void main(String args[]) {
        int arr[] = {33, 3, 4, 5};
        System.out.println("Printing original array:");
        for (int i : arr)
            System.out.println(i);

        System.out.println("Printing clone of the array:");
        int carr[] = arr.clone();
        for (int i : carr)
            System.out.println(i);

        System.out.println("Are both equal?");
        System.out.println(arr == carr);  // false
    }
}
```