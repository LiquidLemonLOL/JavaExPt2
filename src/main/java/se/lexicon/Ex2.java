package se.lexicon;

public class Ex2 {

    static void main() {

        StringBuilder ans = new StringBuilder(IO.readln("Enter email: "));

        int atIndex = ans.indexOf("@");

        String username = ans.substring(0, atIndex);
        String domain = ans.substring(atIndex + 1, ans.length());

        IO.println("Username: " + username);
        IO.println("Domain: " + domain);
    }

}
