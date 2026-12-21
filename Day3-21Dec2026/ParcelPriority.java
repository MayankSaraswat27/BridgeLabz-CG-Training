import java.util.*;
public class ParcelPriority {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Is parcel fragile? (true/false): ");
        boolean fragile = sc.nextBoolean();
        System.out.print("Is parcel perishable? (true/false): ");
        boolean perishable = sc.nextBoolean();
        System.out.print("Is delivery express? (true/false): ");
        boolean express = sc.nextBoolean();
        System.out.print("Enter distance in km: ");
        int distance = sc.nextInt();
        int score = 0;
        if (fragile) {
            score += 40;
        }
        if (perishable) {
            score += 50;
        }
        if (express) {
            score += 30;
        }
        if (distance > 200) {
            score += 20;
        }
        String tier;
        if (score >= 80) {
            tier = "Tier-1 Urgent";
        } else if (score >= 40) {
            tier = "Tier-2 Fast";
        } else {
            tier = "Tier-3 Standard";
        }
        System.out.println("Priority Score: " + score);
        System.out.println("Tier: " + tier);
    }
}
