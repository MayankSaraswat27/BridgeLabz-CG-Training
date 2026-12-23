import java.util.*;
public class BestProfit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter no. of elements: ");
        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.println("Enter the Daily Profit/Loss: ");
        for(int i = 0; i<n; i++){
            arr[i] = sc.nextInt();
        }
        int currSum = arr[0];
        int maxSum = arr[0];
        for(int i = 1; i<n; i++){
            currSum = Math.max(arr[i],currSum+arr[i]);
            maxSum = Math.max(maxSum,currSum);
        }
        System.out.println("Best Unbroken Streak Total: "+maxSum);
    }
}
