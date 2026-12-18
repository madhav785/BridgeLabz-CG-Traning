import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int income = sc.nextInt();
        int totIncome = income;
        int tax = 0;
        
        if(income>1200000){
            tax += (int)((income-1200000)*0.15);
            income = 1200000;
        }if(income>700000){
            tax += (int)((income-700000)*0.10);
            income = 700000;
        }if(income>300000){
            tax += (int)((income-300000)*0.05);
        }
        int cess = (int)(tax*0.04);

        System.out.println("Before Cess : "+tax);
        System.out.println("Cess : "+cess);
        
        tax += cess;
        totIncome -= tax;

        System.out.println("Total tax : "+tax);
        System.out.print("Take Home Income : "+totIncome);
    }
}