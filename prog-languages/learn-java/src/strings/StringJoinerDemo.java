package strings;

import java.util.Objects;
import java.util.StringJoiner;

public class StringJoinerDemo {
    public static String join(CharSequence delimiter, CharSequence... elements) {
        try {
            Objects.requireNonNull(elements);
        } catch (NullPointerException npe) {
            System.out.println("elements objects cannot be null");
            return "";
        }

        try {
            Objects.requireNonNull(delimiter);
        } catch (NullPointerException npe) {
            System.out.println("delimiter objects cannot be null");
            return "";
        }

        StringJoiner sj = new StringJoiner(delimiter);

        for (CharSequence element : elements) {
            sj.add(element);
        }

        return sj.toString();
    }

    public static void main(String[] args) {
        String msg = join(" ", "Hello", "world", "!");
        System.out.println(msg);

        // one of the object is null is treated as normal objects
        String text = join("-", null, " wake up ", " eat ", " write content for JTP ", " eat ", " sleep ");
        System.out.println(text);

        String date = join("/", "10", "12", "1997");
        System.out.println(date);

        String happy = join(":", "10", "12", "1997");
        System.out.println(happy);
    }
}
