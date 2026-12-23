import java.util.*;
public class StockProfit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the no. of elements: ");
        int n = sc.nextInt();
        if (n <= 0) {
            System.out.println("Invalid number of elements");
            return;
        }
        int arr[] = new int[n];
        System.out.println("Enter the Stock Prices: ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int buy = arr[0];
        int maxProfit = 0;
        int buyPrice = 0;
        int sellPrice = 0;
        for (int i = 1; i < n; i++) {
            int profit = arr[i] - buy;
            if (profit > maxProfit) {
                maxProfit = profit;
                buyPrice = buy;
                sellPrice = arr[i];
            }
            buy = Math.min(buy, arr[i]);
        }
        System.out.println("Maximum Profit: " + maxProfit);
        if (maxProfit > 0) {
            System.out.println("Buy Price: " + buyPrice);
            System.out.println("Sell Price: " + sellPrice);
        } else {
            System.out.println("No profitable transaction possible.");
        }
    }
}