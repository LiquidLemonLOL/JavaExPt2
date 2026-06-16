package se.lexicon;

public class Ex8 {

    static void main() {

        int base = Integer.parseInt(IO.readln("Enter base: "));

        for (int i = 1; i <= 10; i++) {
            double ans = Math.pow(base, i);
            IO.println(String.format("%d ^ %-5d = %.1f", base, i, ans));
        }

    }

}
