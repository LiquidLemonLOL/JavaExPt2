package se.lexicon;

public class Ex6 {

    static void main() {

        String ans =  IO.readln("Enter a sentence: ");
        String searchWord = IO.readln("Enter word to find: ");
        int searchWordCount = 0;
        String[] words = ans.split("\\W+");
        for (String word : words) {
            if (word.equalsIgnoreCase(searchWord)) {
                searchWordCount++;
            }
        }

        IO.println("Total words: " + words.length);
        IO.println("\"" + searchWord + "\"" + " appears: " + searchWordCount + " times.");

    }

}
