package se.lexicon;

public class Ex12 {

    static void main() {

        final String CHARS = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";

        int passLen = Integer.parseInt(IO.readln("Enter password length: "));
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < passLen; i++) {
            int randIndex = (int) (Math.random() * CHARS.length());
            sb.append(CHARS.charAt(randIndex));
        }
        IO.println("Generated password: " + sb);
    }

}
