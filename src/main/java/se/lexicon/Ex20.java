package se.lexicon;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Ex20 {

    void main () {

        String name = IO.readln("Enter name: ");
        LocalDate birthDate = LocalDate.parse(IO.readln("Enter birth date (yyyy-MM-dd): "));
        String city = IO.readln("Enter city: ");
        String email = IO.readln("Enter email: ");

        int age = (int) ChronoUnit.YEARS.between(birthDate, LocalDate.now());

        StringBuilder card = new StringBuilder();
        card.append("╔══════════════════════════════╗\n");
        card.append("║         Profile Card         ║\n");
        card.append("╠══════════════════════════════╣\n");
        card.append("║ Age    : ").append(leftPadding(name, 19)).append(" ║\n");
        card.append("║ Age    : ").append(leftPadding(String.valueOf(age), 19)).append(" ║\n");
        card.append("║ City   : ").append(leftPadding(city, 19)).append(" ║\n");
        card.append("║ Email  : ").append(leftPadding(email, 19)).append(" ║\n");
        card.append("╚══════════════════════════════╝");

        IO.println(card.toString());
    }

    public static String leftPadding(String string, int length) {
        return String.format("%1$-" + length + "s", string);
    }

}
