package strings;

class Basics {
    public static void main(String[] args) {
        char[] ch = {'J', 'a', 'v', 'a'};
        String lang = new String(ch);

        System.out.println(ch);   // Java
        System.out.println(lang);  // Java

        System.out.println(ch == lang.toCharArray()); // false, compare object reference

        String name1 = "Java";
        String name2 = "Java";

        System.out.println(name1 == name2); // true

        String name3 = new String("Java");
        System.out.println(name1 == name3);  // false
    }
}
