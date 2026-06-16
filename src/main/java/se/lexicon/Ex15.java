package se.lexicon;

import java.time.LocalDate;

public class Ex15 {

    static void main() {


        int userYear = Integer.parseInt(IO.readln("Enter birth year: "));
        int userMonth = Integer.parseInt(IO.readln("Enter birth month (1-12): "));
        int userDay = Integer.parseInt(IO.readln("Enter birth day: "));

        LocalDate currDate = LocalDate.now();
        LocalDate userDate = LocalDate.of(userYear, userMonth,userDay);

        // calculate age
        int age = currDate.getYear() - userDate.getYear();
        // decrement age if user has not had their birthday yet this year
        if (currDate.getMonthValue() < userDate.getMonthValue() ||
                currDate.getMonthValue() == userDate.getMonthValue() && currDate.getDayOfMonth() < userDate.getDayOfMonth()) {
            age--;
        }

        /* if birthday is NOT after the current date, add +1 year onto counter for next birthday
        as to not get negative values
         */
        LocalDate nextBirthday = userDate.withYear(currDate.getYear());
        if (!nextBirthday.isAfter(currDate)) {
            nextBirthday = nextBirthday.plusYears(1);
        }

        // calculate days between two dates
        long daysUntilNextBirthday = nextBirthday.toEpochDay() - currDate.toEpochDay();

        IO.println("Your age: " + age + " years");
        IO.println("Days until next birthday: " + daysUntilNextBirthday);

    }

}
