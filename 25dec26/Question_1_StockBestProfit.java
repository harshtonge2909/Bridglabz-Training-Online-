import java.util.Scanner;

public class Question_1_StockBestProfit {

    public static void findBestProfit(int[] prices) {
        if (prices.length < 2) {
            System.out.println("Best Trade Profit: Rs 0");
            return;
        }

        int minPrice = prices[0];
        int buyPrice = prices[0];
        int sellPrice = prices[0];
        int bestProfit = 0;

        for (int i = 1; i < prices.length; i++) {
            int profit = prices[i] - minPrice;
            if (profit > bestProfit) {
                bestProfit = profit;
                buyPrice = minPrice;
                sellPrice = prices[i];
            }
            if (prices[i] < minPrice) {
                minPrice = prices[i];
            }
        }

        if (bestProfit > 0) {
            System.out.println("Best Trade Profit: Rs " + bestProfit + " (Buy @ Rs " + buyPrice + ", Sell @ Rs " + sellPrice + ")");
        } else {
            System.out.println("Best Trade Profit: Rs 0");
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of days: ");
        int n = scanner.nextInt();

        int[] prices = new int[n];
        System.out.println("Enter " + n + " daily prices:");
        for (int i = 0; i < n; i++) {
            prices[i] = scanner.nextInt();
        }

        findBestProfit(prices);

        scanner.close();
    }
}
