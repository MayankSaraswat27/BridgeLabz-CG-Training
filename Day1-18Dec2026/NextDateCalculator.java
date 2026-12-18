import java.util.*;

public class NextDateCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Current Date: ");
        String dateInput = sc.next();
        String[] parts = dateInput.split("-");
        int day = Integer.parseInt(parts[0]);
        int month = Integer.parseInt(parts[1]);
        int year = Integer.parseInt(parts[2]);
        int maxDays = 31;
        if (month == 4 || month == 6 || month == 9 || month == 11) {
            maxDays = 30;
        } else if (month == 2) {
            boolean isLeap = (year % 400 == 0) || (year % 4 == 0 && year % 100 != 0);
            maxDays = isLeap ? 29 : 28;
        }
        if (day < maxDays) {
            day++;
        } else {
            day = 1;
            if (month == 12) {
                month = 1;
                year++;
            } else {
                month++;
            }
        }
        System.out.printf("Next Date: %02d-%02d-%04d%n", day, month, year);
    }
}