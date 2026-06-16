package se.lexicon;


import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.Comparator;

public class Ex17 {

    static void main() {

        DateTimeFormatter userTimeInput = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        DateTimeFormatter outputFormat = DateTimeFormatter.ofPattern("eeee, dd MMMM, yyyy 'at' HH:mm");

        //Tried explicit sorting but way too tedious, using arrays instead

        //3 apps, [i][0] is name, [i][1] is datetime
        String[][] apps = new String[3][2];

        //collect name and dates
        for (int i = 0; i < 3; i++) {
            apps[i][0] = IO.readln("Enter appointment " + (i+1) + " name: ");
            apps[i][1] = IO.readln("Enter appointment " + (i+1) + " date-time (yyyy-MM-dd HH:mm): ");
        }

        //comparator to sort over object, compares by the user datetime format by specifying during parse call
        Arrays.sort(apps, (a, b) ->
                LocalDateTime.parse(a[1], userTimeInput).compareTo(LocalDateTime.parse(b[1], userTimeInput))
                );


        IO.println("--------- SCHEDULE ---------");
        /*for each appointment in array, collect datetime through user input format, then print app name +
        datetime as output format with datetime info collected */
        for (String[] app : apps) {
            LocalDateTime dateTime = LocalDateTime.parse(app[1], userTimeInput);
            IO.println(String.format("%-17s - %s", app[0], dateTime.format(outputFormat)));
        }

    }

}
