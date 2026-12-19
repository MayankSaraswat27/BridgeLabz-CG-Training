import java.util.*;
public class SmartThermostat {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Season (S/W): ");
        char season = sc.next().toUpperCase().charAt(0);
        System.out.print("Enter Room Temperature: ");
        double temp = sc.nextDouble();
        String mode;
        String seasonName;
        double targetTemp = temp;
        if (season == 'S') {
            seasonName = "Summer";
            if (temp > 28) {
                mode = "High Cool";
                targetTemp = 22;
            }
            else if (temp >= 23) {
                mode = "Eco Cool";
                targetTemp = 24;
            }
            else {
                mode = "Fan Only";
            }
        }
        else if (season == 'W') {
            seasonName = "Winter";
            if (temp < 16) {
                mode = "High Heat";
                targetTemp = 24;
            }
            else if (temp <= 22) {
                mode = "Eco Heat";
                targetTemp = 20;
            }
            else {
                mode = "Fan Only";
            }
        }
        else {
            System.out.println("Invalid Season");
            sc.close();
            return;
        }
        System.out.println("Season: " + seasonName + " | Temp: " + temp + " C -> Mode: " + mode);
        if (!mode.equals("Fan Only")) {
            System.out.println("Recommended Target Temperature: " + targetTemp + " C");
        }
    }
}
