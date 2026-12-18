import java.util.*;
public class ClockAngleCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Time (HH:MM): ");
        String timeInput = sc.next();
        String[] timeParts = timeInput.split(":");
        int hour = Integer.parseInt(timeParts[0]);
        int minute = Integer.parseInt(timeParts[1]);
        double hourAngle = (hour % 12) * 30 + minute * 0.5;
        double minuteAngle = minute * 6;
        double angleDifference = Math.abs(hourAngle - minuteAngle);
        if (angleDifference > 180) {
            angleDifference = 360 - angleDifference;
        }
        System.out.printf("Smaller Hand Angle at %d:%02d -> %.1f degrees%n", hour, minute, angleDifference);
    }
}
