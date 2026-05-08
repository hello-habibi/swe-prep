# Java String

In Java, string is basically an object that represents sequence of char values. An array of characters works same as 
Java string.

```java
char[] ch={'J','a','v','a'};  
String s=new String(ch);  

System.out.println(ch); // Java
System.out.println(s);  // Java
```

Java String class provides a lot of methods to perform operations on strings such as compare(), concat(), equals(), split(), length(), replace(), compareTo(), intern(), substring() etc.

The java.lang.String class implements Serializable, Comparable and CharSequence interfaces.

![images](./../images/string-implements.png)

**CharSequence Interface**

The CharSequence interface is used to represent the sequence of characters. String, StringBuffer and StringBuilder classes implement it. It means, we can create strings in Java by using these three classes.

![images](./../images/charsequence.png)

The Java String is **immutable** which means it cannot be changed. Whenever we change any string, a new instance is created. For mutable strings, you can use StringBuffer and StringBuilder classes.

Generally, String is a sequence of characters. But in Java, string is an object that represents a sequence of characters. The java.lang.String class is used to create a string object.

## How to create a string object?
There are two ways to create String object:

- By string literal
- By new keyword 

**String Literal**: Java String literal is created by using double quotes. For Example:

```java
String s="welcome";  
```
Each time you create a string literal, the JVM checks the "string constant pool" first. If the string already exists in the pool, a reference to the pooled instance is returned. If the string doesn't exist in the pool, a new string instance is created and placed in the pool. For example:

```java
String s1="Welcome";  
String s2="Welcome"; //It doesn't create a new instance  
```

![images](./../images/java-string-pool.png)

In the above example, only one object will be created. Firstly, JVM will not find any string object with the value "Welcome" in string constant pool that is why it will create a new object. After that it will find the string with the value "Welcome" in the pool, it will not create a new object but will return the reference to the same instance.

> **Note**: String objects are stored in a special memory area known as the "string constant pool".
> 
> To make Java more memory efficient (because no new objects are created if it exists already in the string constant pool).

**By new keyword**: 

```java
String s=new String("Welcome"); //creates two objects and one reference variable  
```

## String Methods
Certainly, here's a table summarizing all the methods in your code, along with their descriptions, examples, `s` values, and expected outputs:

| No. | Method                                                   | Description                                   | Example                                                                 | `s` Value                  | Output                                                                            |
| --- | -------------------------------------------------------- | --------------------------------------------- | ----------------------------------------------------------------------- | -------------------------- | --------------------------------------------------------------------------------- |
| 1   | `charAt(int index)`                                      | Returns char value for the particular index   | `s.charAt(0)`                                                           | "Hello"                    | `H`                                                                               |
|     |                                                          |                                               | `s.charAt(1)`                                                           | "Hello"                    | `e`                                                                               |
|     |                                                          |                                               | `s.charAt(5)`                                                           | "Hello"                    | StringIndexOutOfBoundsException                                                   |
| 2   | `length()`                                               | Returns string length                         | `s.length()`                                                            | "Hello"                    | `5`                                                                               |
| 3   | `substring(int beginIndex)`                              | Returns a substring from `beginIndex` to end  | `s.substring(1)`                                                        | "Hello"                    | "ello"                                                                            |
|     |                                                          | of the string                                 | `s.substring(4)`                                                        | "Hello"                    | "o"                                                                               |
|     |                                                          |                                               | `s.substring(5)`                                                        | "Hello"                    | "" (empty string)                                                                 |
| 4   | `substring(int beginIndex, endIndex)`                    | Returns a substring from `beginIndex` to      | `s.substring(1, 2)`                                                     | "Hello"                    | "e"                                                                               |
|     |                                                          | `endIndex` (exclusive)                        | `s.substring(1, 5)`                                                     | "Hello"                    | "ello"                                                                            |
|     |                                                          |                                               | `s.substring(1, 6)`                                                     | "Hello"                    | StringIndexOutOfBoundsException                                                   |
| 5   | `contains(CharSequence s)`                               | Checks if the string contains a specific      | `s.contains("ello")`                                                    | "Hello"                    | `true`                                                                            |
|     |                                                          | sequence                                      | `s.contains("hello")`                                                   | "Hello"                    | `false`                                                                           |
| 6   | `join(CharSequence delimiter, CharSequence... elements)` | Joins elements with a delimiter               | `String.join(":", "10", "12", "1998")`                                  | N/A                        | "10:12:1998"                                                                      |
|     |                                                          |                                               | `String.join("", "")`                                                   | N/A                        | "" (empty string)                                                                 |
|     |                                                          |                                               | `String.join("-", null, "Nahid", "Hassan")`                             | N/A                        | "null-Nahid-Hassan"                                                               |
|     |                                                          |                                               | `String.join("-", "Nahid", null, "Hassan")`                             | N/A                        | "Nahid-null-Hassan"                                                               |
| 7   | `equals(Object other)`                                   | Compares this string with another object      | `"text".equals("text")`                                                 | N/A                        | `true`                                                                            |
|     |                                                          |                                               | `s1.equals(s2)`                                                         | `s1` and `s2` values       | `true`                                                                            |
| 8   | `isEmpty()`                                              | Checks if the string is empty                 | `s1.isEmpty()`                                                          | "Hello"                    | `false`                                                                           |
|     |                                                          |                                               | `s1.isEmpty()`                                                          | "" (empty string)          | `true`                                                                            |
|     |                                                          |                                               | `s1.isEmpty()`                                                          | `null`                     | NullPointerException                                                              |
| 9   | `isBlank()`                                              | Checks if the string contains only whitespace | `s1.isBlank()`                                                          | "  "                       | `true`                                                                            |
|     |                                                          |                                               | `s1.isBlank()`                                                          | "a"                        | `false`                                                                           |
| 10  | `concat(String str)`                                     | Concatenates a string with another string     | `s1.concat(" is immutable")`                                            | "java string"              | "java string"                                                                     |
|     |                                                          |                                               | `s1.concat(s1).concat(s1)`                                              | "say again "               | "say again say again say again "                                                  |
| 11  | `replace(char oldChar, char newChar)`                    | Replaces all occurrences of `oldChar` with    | `s1.replace('y', 'Y')`                                                  | "say again "               | "saY again "                                                                      |
|     |                                                          | `newChar`                                     | `s1.replace("again ", "again")`                                         | "say again "               | "say again "                                                                      |
| 12  | `equalsIgnoreCase(String anotherString)`                 | Compares strings without considering          | `"jamalpur".equalsIgnoreCase("JamalpUR")`                               | N/A                        | `true`                                                                            |
|     |                                                          | case sensitivity                              |                                                                         |                            |                                                                                   |
| 13  | `split(String regex)`                                    | Splits the string into an array of strings    | `"The name of our university is, University of Rajshahi".split(" ", 0)` | N/A                        | ["The", "name", "of", "our", "university", "is,", "University", "of", "Rajshahi"] |
|     |                                                          | using the specified regex pattern             | `"The name of our university is, University of Rajshahi".split(" ", 1)` | N/A                        | ["The name of our university is, University of Rajshahi"]                         |
|     |                                                          |                                               | `"The name of our university is, University of Rajshahi".split(" ", 3)` | N/A                        | ["The", "name", "of", "our university is, University of Rajshahi"]                |
| 14  | `intern()`                                               | Returns an interned string                    | `s1 = new String("Hello").intern()`                                     | N/A                        | `true`                                                                            |
|     |                                                          |                                               | `s1 = new String("Hello")`                                              | N/A                        | `false`                                                                           |
| 15  | `indexOf(int ch)`                                        | Returns the position of the first occurrence  | `s1.indexOf(100)`                                                       | "abcd"                     | `3` (index of 'd')                                                                |
|     |                                                          | of the specified character or string          | `s1.indexOf(98)`                                                        | "abcd"                     | `1` (index of 'b')                                                                |
|     |                                                          |                                               | `s1.indexOf('c')`                                                       | "abcd"                     | `2` (index of 'c')                                                                |
|     |                                                          |                                               | `s1.indexOf("is")`                                                      | "this is index of example" | `2` (index of "is")                                                               |
|     |                                                          |                                               | `s1.indexOf("index")`                                                   | "this is index of example" | `8` (index of "index")                                                            |
| 16  | `toLowerCase()`                                          | Converts the string to lowercase              | `s1.toLowerCase()`                                                      | "ABCD"                     | "abcd"                                                                            |
| 17   | `toUpperCase()`                            | Converts the string to uppercase                | `s1.toUpperCase()`                | "abcd"             | "ABCD"                        |
| 18   | `trim()`                                   | Removes leading and trailing whitespace        | `s1 = "      Hello with         extra spaces          "` | N/A           | "Hello with         extra spaces" |
| 19   | `valueOf(Object obj)`                      | Converts an object to a string                 | `int age = 20; String.valueOf(age)` | N/A               | "20" (as a String)              |
|      |                                          |                                                | `boolean b = true; String.valueOf(b)` | N/A         | "true" (as a String)            |
| 20   | `endsWith(String suffix)`                 | Checks if the string ends with a specific       | `s1.endsWith("t")`              | "java by javatpoint" | `true`                         |
|      |                                          | suffix                                         | `s1.endsWith("point")`          | "java by javatpoint" | `true`                         |
| 21   | `startsWith(String prefix)`               | Checks if the string starts with a specific     | `s1.startsWith("j")`             | "java by javatpoint" | `true`                         |
|      |                                          | prefix                                         | `s1.startsWith("java")`          | "java by javatpoint" | `true`                         |
| 22   | `getChars(int srcBegin, int srcEnd, char[] dest, int destBegin)` | Copies characters from the source string to the destination array | `s1.getChars(0, 8, dest, 2)` | "abcdefghijklmnop" | "  abcdefgh"                    |
|      |                                          |                                                | `s1.getChars(0, 8, dest, 0)`     | "abcdefghijklmnop" | "abcdefgh  "                    |
|      |                                          |                                                | `s1.getChars(0, 10, dest, 0)`    | "abcdefghijklmnop" | "abcdefghij"                    |
| 23   | `lastIndexOf(int ch)`                     | Returns the index of the last occurrence of a  | `s1.lastIndexOf('s')`            | "this is index of example" | `6` (index of 's')              |
|      |                                          | specified character in the string              |                                   |                    |                                |
| 24   | `toCharArray()`                           | Converts the string to a character array       | `char[] chars = s1.toCharArray()`  | "this is index of example" | Character array with the string's characters |


