package se.lexicon;

public class Ex9 {

    static void main() {

        double sideA = Double.parseDouble(IO.readln("Enter side A: "));
        double sideB = Double.parseDouble(IO.readln("Enter side B: "));
        double sideC = Double.parseDouble(IO.readln("Enter side C: "));

        IO.println("Longest side: " + Math.max(sideA, Math.max(sideB, sideC)));
        if ((Math.pow(sideA, 2) + Math.pow(sideB, 2) == Math.pow(sideC, 2))) {
            IO.println("This IS a right triangle.");
        }
        else {
            IO.println("This is NOT a right triangle.");
        }

    }

}
