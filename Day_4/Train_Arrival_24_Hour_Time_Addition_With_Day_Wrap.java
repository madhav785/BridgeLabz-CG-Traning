import java.util.Scanner;
public class Train_Arrival_24_Hour_Time_Addition_With_Day_Wrap{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int arrivalHour = sc.nextInt();
        int arrivalMinute = sc.nextInt();
        int traveltime = sc.nextInt();

        
        int totalMinutes = arrivalHour * 60 + arrivalMinute + traveltime;
        int extraDays  = totalMinutes/1440;
        int newHour = (totalMinutes / 60) % 24;
        int newMinute = totalMinutes % 60;
        System.out.println(newHour + " " + newMinute);

    }
}