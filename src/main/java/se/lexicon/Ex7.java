package se.lexicon;

public class Ex7 {

    static void main() {

        double radius = Double.parseDouble(IO.readln("Enter radius: "));
        double area = Math.pow(radius, 2) * Math.PI;
        double circumference = 2 * Math.PI * radius;
        IO.println(String.format("Area:          %8.2f", area));
        IO.println(String.format("Circumference: %8.2f", circumference));
    }

}
