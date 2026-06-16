package se.lexicon;
import java.util.Random;


public class Ex11 {


    static void main() {

        int rolls = Integer.parseInt(IO.readln("How many rolls? "));
        int max = 6, min = 1;
        Random rand = new Random();
        int doublesCount = 0;

        for (int i = 1; i <= rolls; i++) {
            int roll1 = rand.nextInt(max - min + 1) + min;
            int roll2 = rand.nextInt(max - min + 1) + min;
            if (roll1 == roll2) {
                doublesCount++;
                IO.println(String.format("Roll %d: %d + %d = %d  DOUBLE!", i, roll1, roll2, (roll1 + roll2)));
            }
            else {
                IO.println(String.format("Roll %d: %d + %d = %d", i, roll1, roll2, (roll1 + roll2)));
            }
        }
        IO.println(String.format("Doubles rolled: %d out of %d", doublesCount, rolls));
    }

}
