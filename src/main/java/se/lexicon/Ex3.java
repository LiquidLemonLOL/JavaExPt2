package se.lexicon;

public class Ex3 {

    static void main() {
        String ans = IO.readln("Enter a sentence: ");
        int vowels = 0, consonants = 0, digits = 0, spaces = 0;

        // using built-in methods
        for (char ch : ans.toCharArray()) {
            if (Character.isDigit(ch)) {
                digits++;
            }
            else if (Character.isWhitespace(ch)) {
                spaces++;
            }
            else if (Character.isLetter(ch)) {
                char lowerCase = Character.toLowerCase(ch);
                // if the check returns any index for a vowel, increase vowel count, if not -> increase consonant count
                if ("aeiou".indexOf(lowerCase) != -1) {
                    vowels++;
                } else {
                    consonants++;
                }
            }
        }
    IO.println("Vowels    : " + vowels);
    IO.println("Consonants: " + consonants);
    IO.println("Digits    : " + digits);
    IO.println("Spaces    : " + spaces);
    }

}
