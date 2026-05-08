package pracsrc;

public class TimeConversion {
    public static void main(String[] args) {
        String time24H = "00:00"; // HH:MM
                                  // 12:00 AM

        String[] timeParts = time24H.split(":");

        int hours = Integer.parseInt(timeParts[0]);
        int minutes = Integer.parseInt(timeParts[1]);

        String period = hours >= 12 ? "PM" : "AM";
        hours = hours > 12 ? hours - 12 : hours;
        hours = hours == 0 ? 12 : hours;

        String time12H = String.format("%02d:%02d %s", hours, minutes, period);

        System.out.println("12H Format " + time12H);
    }
}
