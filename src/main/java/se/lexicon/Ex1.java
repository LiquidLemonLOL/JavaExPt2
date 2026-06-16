package se.lexicon;

public class Ex1 {

    static void main() {



        String ans = IO.readln("Enter a word: ");

        // using built-in reverse method
        long startTime1 = System.nanoTime();
        String revAns = new StringBuilder(ans).reverse().toString();
        IO.println("Reversed: " + revAns);
        long stopTime1 = System.nanoTime();
        long timeElapsed = stopTime1 - startTime1;
        IO.println("Time elapsed: "+ timeElapsed);

        // using manual reversing
        long startTime2 = System.nanoTime();
        StringBuilder sb = new StringBuilder();
        for (int i = ans.length() - 1; i >= 0; i--) {
            sb.append(ans.charAt(i));
        }
        IO.println("Reversed: " + sb);
        long stopTime2 = System.nanoTime();
        timeElapsed = stopTime2 - startTime2;
        IO.println("Time elapsed: "+ timeElapsed);
    }


}
