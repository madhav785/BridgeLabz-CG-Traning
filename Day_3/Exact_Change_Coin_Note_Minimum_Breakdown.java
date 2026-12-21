import java.util.Scanner;

public class Exact_Change_Coin_Note_Minimum_Breakdown {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int paid = sc.nextInt();
        int amount = sc.nextInt();
        int extra  = paid-amount;
        System.out.print("Change Owned : "+extra+" :: ");
        
        if(extra>=500){
            System.out.print("500 x "+(extra/500)+" | ");
            extra %= 500;
        }if(extra>=200){
            System.out.print("200 x "+(extra/200)+" | ");
            extra %= 200;
        }if(extra>=100){
            System.out.print("100 x "+(extra/100)+" | ");
            extra %= 100;
        }if(extra>=50){
            System.out.print("50 x "+(extra/50)+" | ");
            extra %= 50; 
        }if(extra>=20){
            System.out.print("20 x "+(extra/20)+" | ");
            extra %= 20;
        }if(extra>=10){
            System.out.print("10 x "+(extra/10)+" | ");
            extra %= 10;
        }if(extra>=5){
            System.out.print("5 x "+(extra/5)+" | ");
            extra %= 5;
        }if(extra>=2){
            System.out.print("2 x "+(extra/2)+" | ");
            extra %= 2;
        }if(extra>=1){
            System.out.print("1 x "+(extra/1)+" | ");
            extra %= 1;
        }
    }
}
