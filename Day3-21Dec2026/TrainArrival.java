import java.util.*;
public class TrainArrival {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter departure hour: ");
        int hour = sc.nextInt();
        System.out.print("Enter departure minute: ");
        int minute = sc.nextInt();
        System.out.print("Enter travel duration in minutes: ");
        int duration = sc.nextInt();
        int totalMinutes = (hour * 60) + minute + duration;
        int days = totalMinutes / 1440;
        int remainingMinutes = totalMinutes % 1440;
        int arrivalHour = remainingMinutes / 60;
        int arrivalMinute = remainingMinutes % 60;
        System.out.printf("Arrival Time: %02d:%02d (+%d day)%n", arrivalHour, arrivalMinute, days);
    }
}
