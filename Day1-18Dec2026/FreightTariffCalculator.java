import java.util.*;
public class FreightTariffCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Destination Zone (N, S, E, W): ");
        char zone = Character.toUpperCase(sc.next().charAt(0));
        System.out.print("Enter Shipment Weight (kg): ");
        double weight = sc.nextDouble();
        System.out.print("Is Cargo Hazardous? (Yes/No): ");
        String hazardInput = sc.next();
        boolean isHazardous = hazardInput.equalsIgnoreCase("Yes");
        System.out.print("Is Overnight Priority? (Yes/No): ");
        String priorityInput = sc.next();
        boolean isPriority = priorityInput.equalsIgnoreCase("Yes");
        double rate = 0.0;
        if (zone == 'N') {
            rate = 12.0;
        } else if (zone == 'S') {
            rate = 15.0;
        } else if (zone == 'E') {
            rate = 18.0;
        } else if (zone == 'W') {
            rate = 14.0;
        } else {
            System.out.println("Invalid zone entered.");
            return;
        }
        
        double baseCharge = weight * rate;
        double heavyFee = (weight > 50) ? (baseCharge * 0.10) : 0.0;
        double hazardFee = isHazardous ? 500.0 : 0.0;
        double combinedTotal = baseCharge + heavyFee + hazardFee;
        double finalTotal = isPriority ? (combinedTotal * 1.25) : combinedTotal;

        System.out.printf("Zone Base Charge : Rs %.2f%n", baseCharge);
        System.out.printf("Heavy Fee (10%%)  : Rs %.2f%n", heavyFee);
        System.out.printf("Hazard Escort Fee: Rs %.2f%n", hazardFee);
        if (isPriority) {
            System.out.printf("Priority Total   : Rs %.2f%n", finalTotal);
        } else {
            System.out.printf("Standard Total   : Rs %.2f%n", finalTotal);
        }
    }
}