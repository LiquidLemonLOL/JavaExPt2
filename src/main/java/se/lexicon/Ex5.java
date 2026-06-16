package se.lexicon;

public class Ex5 {

    static void main() {

        String ans = IO.readln("Enter a word: ");
        String revAns = new StringBuilder(ans).reverse().toString();

        if (ans.equalsIgnoreCase(revAns)) {
            IO.println(ans + " is a palindrome.");
        }
        else {
            IO.println(ans + " is NOT a palindrome.");
        }

    }

}
