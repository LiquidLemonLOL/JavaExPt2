package se.lexicon;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Ex14 {

    static void main() {

        LocalDate date = LocalDate.now();

        String day = date.format(DateTimeFormatter.ofPattern("EEEE"));
        String month = date.format(DateTimeFormatter.ofPattern("MMMM"));
        int dayNum = date.getDayOfMonth();
        int yearNum = date.getYear();

        IO.println(String.format("Today is: %s, %d %s %d", day, dayNum, month, yearNum));
        switch(date.getDayOfWeek()) {
            case SUNDAY, SATURDAY ->
                IO.println("It is a weekend.");
            default ->
                IO.println("It is a weekday.");
        }


    }

}
