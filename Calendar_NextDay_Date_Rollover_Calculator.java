import java.util.*;
public class Calendar_NextDay_Date_Rollover_Calculator {
    public static void main(String[] args) {
        HashSet<Integer> thirtyOne = new HashSet<>();
        Collections.addAll(thirtyOne, 1, 3, 5, 7, 8, 10, 12);

        Scanner sc = new Scanner(System.in);
        String date = sc.nextLine();

        int day = Integer.parseInt(date.substring(0,2));
        int mon = Integer.parseInt(date.substring(3,5));
        int yer = Integer.parseInt(date.substring(6));

        if(mon == 2){
            if(yer%4!=0){
                if(day==28){
                    day = 01;
                    mon = 03;
                }else{
                    day++;
                }
            }else{
                if(day==29){
                    day = 01;
                    mon = 03;
                }else{
                    day++;
                }
            }
        }else if(thirtyOne.contains(mon)){
            if(day == 31){
                day = 1;
                mon++;
            }else{
                day++;
            }
        }else{
            if(day == 30){
                day = 1;
                mon++;
            }else{
                day++;
            }
        }
        if(mon>12){
            mon = 1;
            yer++;
        }
        System.out.print(day+"-"+mon+"-"+yer);
    }
}

