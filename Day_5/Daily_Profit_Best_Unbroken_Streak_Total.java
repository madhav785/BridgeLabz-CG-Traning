import java.util.Scanner;
public class Daily_Profit_Best_Unbroken_Streak_Total {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int no_of_days = sc.nextInt();
        int[] profits = new int[no_of_days];
        int totalProfit = 0;
        int currentStreak = 0;
        int bestStreak = 0;

        for(int i = 0; i < no_of_days; i++){
            profits[i] = sc.nextInt();
        }

        for(int profit : profits){
            totalProfit += profit;

            if(profit > 0){
                currentStreak++;
                if(currentStreak > bestStreak){
                    bestStreak = currentStreak;
                }
            } else {
                currentStreak = 0;
            }
        }

        System.out.println("Total Profit: " + totalProfit);
        System.out.println("Best Unbroken Streak of Profits: " + bestStreak);
    }
}
