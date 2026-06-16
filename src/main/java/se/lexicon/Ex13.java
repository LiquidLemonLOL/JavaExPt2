package se.lexicon;

public class Ex13 {

    static void main() {

        StringBuilder sb = new StringBuilder();
        double total = 0.00;

        while (true) {
            String itemName = IO.readln("Enter item name (or 'done'): ");
            if (itemName.equalsIgnoreCase("done")) {
                break;
            }
            double itemPrice = Double.parseDouble(IO.readln("Enter price: "));
            total += itemPrice;
            sb.append(String.format("%-24s %.2f", itemName, itemPrice)).append("\n");
        }
        if (!sb.isEmpty()) {
            sb.delete(sb.length() - 1, sb.length());
        }
        IO.println("==============================");
        IO.println("           Receipt            ");
        IO.println("==============================");
        IO.println(sb.toString());
        IO.println("------------------------------");
        IO.println(String.format("Grand total: %17.2f", total));
        IO.println("===============================");
    }

}
