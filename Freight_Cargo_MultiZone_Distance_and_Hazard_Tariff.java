import java.util.*;
public class Freight_Cargo_MultiZone_Distance_and_Hazard_Tariff {
    public static void main(String[] args){
        // Scanner sc = new Scanner(System.in);
        // char zone = sc.next().charAt(0);
        // double weight = sc.nextDouble();
        // boolean Hazardous = sc.nextBoolean();
        // boolean priority = sc.nextBoolean();

        // double rate = 0;
        // switch (zone) {
        //     case 'N':
        //         rate=12;
        //         break;
        //     case 'S':
        //         rate=15;
        //         break;
        //     case 'E':
        //         rate=18;
        //         break;
        //     case 'W':
        //         rate=14;
        //         break;
        //     default:
        //         System.out.println("Invalid zone");
        //         return;
        // }
        // double baseCharge = weight * rate;
        // double heavyCharge = 0;
        // if(weight > 50) {
        //     heavyCharge = baseCharge * 0.10;
        // }
        // double hazardCharge = 0;
        // if(Hazardous) {
        //     hazardCharge = 500;
        // }
        // double total = baseCharge + heavyCharge + hazardCharge;
        // if(priority) {
        //     total *=1.25;
        // }
        // System.out.println("Base charge: " + baseCharge);
        // System.out.println("Heavy charge: " + heavyCharge);
        // System.out.println("Hazard charge: " + hazardCharge);
        // System.out.println("Total charge: " + total);



        HashMap<Character, Integer> map = new HashMap<>();
        map.put('N',12);
        map.put('S',15);
        map.put('E',18);
        map.put('W',14);
        Scanner sc = new Scanner(System.in);
        char zone = sc.next().charAt(0);
        int weight = sc.nextInt();
        boolean priority = sc.nextBoolean();
        boolean hazard = sc.nextBoolean();

        int fee = weight*map.get(zone);
        System.out.println("Zone Base Charge : "+fee);
        if(weight>50)fee += (int)(fee*0.10);
        
        System.out.println("heavy Weight Fees : "+fee);
        if(hazard)fee += 500;
        
        System.out.println("Hazardous Fees : "+fee);
        if(priority) fee *= 1.25;
        
        System.out.print("Total Fees : "+fee);
        
    }
}


