import java.util.Scanner;

public class Smart_Thermostat_Seasonal_Energy_Mode_Selector {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char season = Character.toUpperCase(sc.next().charAt(0));
        int temp = sc.nextInt();
        String mode = "";
        int targetTemp = 0;

        if (season == 'S') {
            if (temp > 28) {
                mode = "High Cool";
                targetTemp = 22;
            } else if (temp >= 23 && temp <= 28) {
                mode = "Eco Cool";
                targetTemp = 24;
            } else {
                mode = "Fan Only";
                targetTemp = temp;
            }

            System.out.println("Season: Summer | Temp: " + temp +
                    "°C -> Mode: " + mode);
            System.out.println("Recommended Target Temperature: " + targetTemp + "°C");

        } else if (season == 'W') {
            if (temp < 16) {
                mode = "High Heat";
                targetTemp = 24;
            } else if (temp >= 16 && temp <= 22) {
                mode = "Eco Heat";
                targetTemp = 20;
            } else {
                mode = "Fan Only";
                targetTemp = temp;
            }

            System.out.println("Season: Winter | Temp: " + temp +
                    "°C -> Mode: " + mode);
            System.out.println("Recommended Target Temperature: " + targetTemp + "°C");

        } else {
            System.out.println("Invalid Season! Please enter S or W.");
        }

        sc.close();
    }
}