package Day_2;
import java.util.*;
public class ThreeFactor_Loan_Approval_Risk_Tier_Screener{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int creditScore = sc.nextInt();
        double annualIncome = sc.nextDouble();
        int debtToIncomeRatio = sc.nextInt();

        if(creditScore <600){
            System.out.println("Rejected");
        }
        else if(creditScore >=750 && debtToIncomeRatio <=40){
            System.out.println("Prime Approval");
        }
        else if(creditScore >=600 && creditScore <750 && debtToIncomeRatio <=35 && annualIncome >=400000){
            System.out.println("Standard Approval");
        }
        else{
            System.out.println("Manual Review");
        }

    }
}
