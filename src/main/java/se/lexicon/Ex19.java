package se.lexicon;

public class Ex19 {

    void main () {

        int choice = Integer.parseInt(IO.readln("Choose conversion: \n 1. km -> miles \n 2. kg -> lbs \n 3. °C -> °F / K \n"));

        if (choice == 1) {
            double km = Double.parseDouble(IO.readln("Enter value in km: "));
            double miles = Math.round(convert(km) * 100) / 100.0;
            IO.println(km + " km" + " = " + miles + " miles");
        }
        else if (choice == 2) {
            double kg = Double.parseDouble(IO.readln("Enter value in kg: "));
            double lbs = Math.round(convert(kg, "lbs") * 100) / 100.0;
            IO.println(kg + " kg" + " = " + lbs + " lbs");
        }
        else if (choice == 3) {
            double celsius = Double.parseDouble(IO.readln("Enter value in celsius: "));
            double fahrenheit = Math.round(convert(celsius, true) * 100) / 100.0;
            double kelvin = Math.round(convert(celsius, false) * 100) / 100.0;
            IO.println(celsius + " °C " + "= " + fahrenheit + " °F or " + kelvin + " °K");
        }
        else {
            IO.println("Invalid choice.");
        }


    }

    public static double convert(double km){
        return km * 0.6213371;

    }

    public static double convert(double kg, String unit){
        return kg * 2.20462;
    }

    public static double convert(double celsius, boolean toFahrenheit) {
        if (toFahrenheit) {
            return ((celsius * 1.8) + 32);
        }
        else {
            return celsius + 273.15;
        }
    }
}
