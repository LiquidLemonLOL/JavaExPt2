package se.lexicon;

public class Ex4 {


    static void main() {
        String ans = IO.readln("Enter full name: ");
        StringBuilder initials = new StringBuilder();
        String[] words = ans.split(" ");

        for (String word : words) {
            if (!word.isEmpty()) {
                initials.append(word.toUpperCase().charAt(0) + ".");
            }
        }

        IO.println("Initials: " + initials);
    }


}
