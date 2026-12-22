import java.util.Scanner;
public class Parcel_Delivery_Priority_Lane_Score_Assigner {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int rating_score =0;
        boolean fragile = sc.nextBoolean();
        boolean perishable = sc.nextBoolean();
        boolean express =sc.nextBoolean();
        int distance = sc.nextInt();
        if(fragile){
            rating_score += 40;
        }
        if(perishable){
            rating_score += 50;
        }
        if(express){
            rating_score += 30;
        }
        if(distance>=200){
            rating_score += 20;
        }

        if(rating_score >=80){

            System.out.println("Tier-1 Urgent");
        }
        else if (rating_score <=79 && rating_score >=40){
            System.out.println("Tier-2 Fast");
        }
        else{
            System.out.println("Tier-3 Standard");
        }
    }
}
