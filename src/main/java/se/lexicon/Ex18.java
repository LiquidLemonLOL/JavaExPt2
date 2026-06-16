package se.lexicon;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Ex18 {

    void main () {

        // input format same as default parse
        DateTimeFormatter outputFormat = DateTimeFormatter.ofPattern("dd/MM/yyyy (eeee)");

        LocalDate startDate = LocalDate.parse(IO.readln("Enter start date (yyyy-MM-dd): "));
        LocalDate endDate = LocalDate.parse(IO.readln("Enter end date (yyyy-MM-dd): "));

        while (!startDate.isAfter(endDate)) {
            IO.println(startDate.format(outputFormat));
            startDate = startDate.plusDays(1);
        }

    }

}
