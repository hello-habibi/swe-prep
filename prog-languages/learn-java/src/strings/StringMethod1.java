package strings;

import java.util.ArrayList;

public class StringMethod1 {
    public static void main(String[] args) {
        String s = "Hello";

        // 1. char charAt(int index): returns char value of this index
        System.out.println(s.charAt(0));
        System.out.println(s.charAt(1));
        // System.out.println(s.charAt(5)); // StringIndexOutOfBoundsException


        // 2. int length(): returns string length
        System.out.println(s.length());

        // 5. String substring(int beginIndex)
        System.out.println(s.substring(1)); // [1, 5) ello
        System.out.println(s.substring(4)); // [4, 5) 0
        System.out.println(s.substring(5)); // [5, 5)

        // 6. String substring(int beginIndex, endIndex) : returns strings [begin, end)
        System.out.println(s.substring(1, 2)); // e
        System.out.println(s.substring(1, 5)); // ello, 5- is the length of the string
        // System.out.println(s.substring(-1,-2)); // no negative indexing
        // System.out.println(s.substring(1, 6));  // StringIndexOutOfBoundsException

        // 7. boolean contains(charSequence s) : return true of false
        // case-sensitive
        System.out.println(s.contains("ello")); // true
        System.out.println(s.contains("hello")); // false

        // 8. static String join(charSequence delimiter, charSequence... elements)
        /**
         * Internally how it works...??
         * Internally it implements Java StringJoiner class
         * String Joiner class required two CharSequences, you cannot pass null objects.
         */

        // requires not null (delimiter (CharSequence), variable length CharSequence)
        String date = String.join(":", "10", "12", "1998");
        System.out.println(date);

        System.out.println(String.join("", ""));  // empty string
        // System.out.println(String.join(null, "nahid", "hassan")); // NullPointerException
        // System.out.println(String.join(null, null, null)); // NPE

        System.out.println(String.join("-", null, "Nahid", "Hassan")); // null-Nahid-Hassan
        System.out.println(String.join("-", "Nahid", null, "Hassan")); // Nahid-null-Hassan

        // 9. equals()
        String s1 = null;
        String s2 = null;

        System.out.println(s1 == s2); // true

        System.out.println("text".equals("text")); // true
        s1 = "hello";
        s2 = "hello";
        System.out.println(s1 == s2); // true
        System.out.println(s1.equals(s2)); // true

        ArrayList<String> list = new ArrayList<>();
        list.add("One");
        list.add("two");
        list.add("three");

        String one = "One";
        for (String str : list) {
            if (str.equals(one)) {
                System.out.println("One exists!");
            }
        }

        // boolean isEmpty() : if length == 0 returns true else false
        System.out.println(s1.isEmpty());
        s1 = "";
        System.out.println(s1.isEmpty());
        s1 = null;
        System.out.println(s1 == null);
        // Exception in thread "main" java.lang.NullPointerException:
        // Cannot invoke "String.isEmpty()" because "s1" is null
        // System.out.println(s1.isEmpty());

        s1 = "  ";
        System.out.println(s1.length());
        System.out.println(s1.isEmpty());
        System.out.println(s1.isBlank()); // true
        s1 = "       a          ";
        System.out.println(s1.isBlank()); // false

        // String concat(CharSequence s)
        s1 = "java string";
        // The string s1 does not get changed, even though it is invoking the method
        // concat(), as it is immutable. Therefore, the explicit assignment is required here.
        s1.concat("is immutable");
        System.out.println(s1);
        s1 = s1.concat(" is immutable so assign it explicitly");
        System.out.println(s1);

        s1 = "say again ";
        s1 = s1.concat(s1).concat(s1);
        System.out.println(s1);

        // The Java String class replace() method returns a string
        // replacing all the old char or CharSequence to new char or CharSequence.

        // String replace(char oldChar, char newChar)
        // String replace(CharSequence oldChar, CharSequence newChar)

        // @@@ NullPointerException: if the replacement or target is equal to null.

        s1 = s1.replace('y', 'Y');
        System.out.println(s1);
        System.out.println(s1.length());
        s1 = s1.replace("again ", "again");
        System.out.println(s1 + " -> " + s1.length());

        // equalsIgnoreCase
        System.out.println("jamalpur".equalsIgnoreCase("JamalpUR")); // true

        // String split(regex)
        // String split(regex, limit)
        // PatternSyntaxException if pattern for regular expression is invalid

        // \\s mean whitespace
        String[] words = "The name of our university is, University of Rajshahi".split(" ", 0);
        System.out.println(words.length);
        // The <> name <> of <> our <> university <> is, <> University <> of <> Rajshahi <>
        for (String word : words) {
            System.out.print(word + " <> ");
        }
        System.out.println();

        words = "The name of our university is, University of Rajshahi".split(" ", 1);
        System.out.println(words.length);
        // The name of our university is, University of Rajshahi <>
        for (String word : words) {
            System.out.print(word + " <> ");
        }
        System.out.println();

        words = "The name of our university is, University of Rajshahi".split(" ", 3);
        System.out.println(words.length);
        // The <> name <> of our university is, University of Rajshahi <>
        for (String word : words) {
            System.out.print(word + " <> ");
        }
        System.out.println();

        // intern
        // return
        s1 = new String("Hello").intern();
        s2 = new String("Hello").intern();
        System.out.println(s1 == s2);

        s1 = new String("Hello");
        s2 = new String("Hello");
        System.out.println(s1 == s2);


        // indexOf
        // returns the position of the first occurrence of the specified
        // character or string in a specified string.
        s1 = "abcd";
        System.out.println(s1.indexOf(100)); // 3, 100 is the d - ascii value
        System.out.println(s1.indexOf(98)); // 1
        System.out.println(s1.indexOf('c')); // 2

        s1 = "this is index of example";
        //passing substring
        int index1 = s1.indexOf("is");//returns the index of is substring
        int index2 = s1.indexOf("index");//returns the index of index substring
        System.out.println(index1 + "  " + index2);//2 8

        //passing substring with from index
        int index3 = s1.indexOf("is", 4);//returns the index of is substring after 4th index
        System.out.println(index3);//5 i.e. the index of another is

        //passing char value
        int index4 = s1.indexOf('s');//returns the index of s char value
        System.out.println(index4);//3


        // toLowerCase()
        s1 = "ABCD";
        System.out.println(s1.toLowerCase()); // abcd

        // toUpperCase()
        s1 = "abcd";
        System.out.println(s1.toUpperCase()); // ABCD

        // trim(): remove beginning and ending spaces
        s1  = "      Hello with         extra spaces          ";
        System.out.println(s1);
        System.out.println(s1.trim());  // Hello with         extra spaces

        // String.valueOf() -> convert to String
        int age = 20;
        String ageStr = String.valueOf(age);
        System.out.println(ageStr instanceof String); // true

        boolean b = true;
        String boolStr = String.valueOf(b);
        System.out.println(boolStr.length());
        System.out.println(boolStr instanceof String);

        // endsWith(String suffix)
        s1="java by javatpoint";
        System.out.println(s1.endsWith("t")); // true
        System.out.println(s1.endsWith("point")); // true

        // startsWith(String prefix)
        s1="java by javatpoint";
        System.out.println(s1.startsWith("j")); // true
        System.out.println(s1.startsWith("java")); // true

        // getChars(src BeginIndex, src endIndex, dest[] char, dest BeginIndex)
        s1 = "abcdefghijklmnop";
        char [] dest = new char[10];
        s1.getChars(0, 8, dest, 2);
        System.out.println(dest); // __abcdefgh

        s1.getChars(0, 8, dest, 0);
        System.out.println(dest); // abcdefgh__

        s1.getChars(0, 10, dest, 0);
        System.out.println(dest); // abcdefghij

        // lastIndexOf(ch)
        // lastIndexOf(ch, int fromIndex)
        // lastIndexOf(String)
        // lastIndexOf(String, fromIndex)
        s1="this is index of example";//there are 2 's' characters in this sentence
        index1 = s1.lastIndexOf('s');
        System.out.println(index1);//6

        // The java string toCharArray() method converts this string into character array.
        char [] chars = s1.toCharArray();
        System.out.println(chars);

        for( int i = 0; i < chars.length; i++) {
            System.out.println(chars[i]);
        }
    }
}
