package Day_2;

import java.util.Scanner;

public class Hotel_RoomTariff_With_Season_Weekend_Breakfast_Rules {
    public static void main(String[] ags){
        Scanner sc = new Scanner(System.in);
        char roomType = sc.next().charAt(0);
        int nights=sc.nextInt();
        boolean peakSeason=sc.nextBoolean();
        boolean isWeekend=sc.nextBoolean();
        boolean breakfastIncluded=sc.nextBoolean();

        int billAmount=0;

        switch(roomType){
            case 'S':
                billAmount=2500;
                break;
            case 'D':
                billAmount=4000;
                break;
            case 'U':
                billAmount=7000;
                break;
        }
        billAmount*=nights;
        if(peakSeason){
            billAmount+=billAmount*0.25;
        }
        if(isWeekend){
            billAmount +=500*nights;
        }
        if(breakfastIncluded){
            billAmount+=350*nights;
        }
        System.out.println("Total Bill Amount : "+billAmount);

    }
}
