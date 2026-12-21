import java.util.Scanner;

public class Water_Supply_Meter_Tiered_Commercial_Bill {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        double usage = sc.nextDouble();
        double usage_charge = 0;
        double rebate = 0;
        double levy = 0;
        double total;

        if(usage <=20){
            usage_charge = usage*15;
        }
        else if(usage <=50){
            usage_charge = (20*15)+(usage-20)*20;
        }
        else{
            usage_charge = (20*15)+(30*20)+(usage-50)*42;
        }

        if(usage<15){
            rebate = 100;
            total = usage_charge - rebate;
            System.out.println("Rebate: "+rebate);
            System.out.println("usage_charge: "+usage_charge);
            System.out.println("Total Bill: "+total);
        }
        else if(usage>60){
            levy = usage_charge*0.12;
            total = usage_charge + levy;
            System.out.println("Levy: "+levy);
            System.out.println("usage_charge: "+usage_charge);
            System.out.println("Total Bill: "+total);
        }
        else{
            total = usage_charge;
            System.out.println("usage_charge: "+usage_charge);
            System.out.println("Total Bill: "+total);
           
        }

    }
}
