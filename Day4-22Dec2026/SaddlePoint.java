import java.util.*;
public class SaddlePoint {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of rows: ");
        int rows = sc.nextInt();
        System.out.print("Enter number of columns: ");
        int cols = sc.nextInt();
        int[][] arr = new int[rows][cols];
        System.out.println("Enter matrix elements:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                arr[i][j] = sc.nextInt();
            }
        }
        boolean found = false;
        for (int i = 0; i < rows; i++) {
            int min = arr[i][0];
            int col = 0;
            for (int j = 1; j < cols; j++) {
                if (arr[i][j] < min) {
                    min = arr[i][j];
                    col = j;
                }
            }
            boolean isMax = true;
            for (int k = 0; k < rows; k++) {
                if (arr[k][col] > min) {
                    isMax = false;
                    break;
                }
            }
            if (isMax) {
                System.out.println("Saddle Point: " + min + " at (Row " + (i + 1) + ", Col " + (col + 1) + ")");
                found = true;
            }
        }
        if (!found) {
            System.out.println("No Saddle Point Found");
        }
    }
}
