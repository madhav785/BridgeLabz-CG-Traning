import java.util.*;
public class Clock_Angle_Between_Hour_and_Minute_Hands {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String time = sc.nextLine();

        int hour = Integer.parseInt(time.substring(0,1));
        int min = Integer.parseInt(time.substring(2));
        int angle = ((hour%12)*30)+(int)(min*0.5);
        int angleMin = min*6;
        System.out.print(Math.abs(angle-angleMin));
    }
}