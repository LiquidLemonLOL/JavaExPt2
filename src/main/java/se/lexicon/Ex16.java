package se.lexicon;

import java.time.LocalDate;

public class Ex16 {


    static void main() {

        LocalDate today = LocalDate.now();
        String eventName = IO.readln("Enter event name: ");
        LocalDate eventDate = LocalDate.parse(IO.readln("Enter event date: (yyyy-MM-dd) "));


        long days = eventDate.toEpochDay() - today.toEpochDay();

        if (days > 0) {
            IO.println(eventName + " is in " + days + " days!");
        } else if (days < 0) {
            IO.println(eventName + " was " + Math.abs(days) + " days ago.");
        } else {
            // days = 0
            IO.println(eventName + " is today!");
        }


    }

}
