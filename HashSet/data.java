// package HashSet;

import java.util.Calendar;
import java.util.TimeZone;

public class data {
    public static void main(String[] args) {
        // System.out.println(System.currentTimeMillis() / 1000 / 3600 / 24/365);
        // System.out.println(Long.MAX_VALUE);
        // System.out.println(System.currentTimeMillis());

        Calendar cl = Calendar.getInstance(TimeZone.getTimeZone("Asia/Singapore"));
        System.out.println(cl.getCalendarType());
        System.out.println(cl.getTimeZone().getID());
    }
}

