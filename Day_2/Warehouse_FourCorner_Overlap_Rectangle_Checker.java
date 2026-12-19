package Day_2;

import java.util.Scanner;

public class Warehouse_FourCorner_Overlap_Rectangle_Checker {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        //Rec1 coords
        int x1 = sc.nextInt();
        int y1 = sc.nextInt();
        int x2 = sc.nextInt(); 
        int y2 = sc.nextInt();
        //Rec2 coords
        int x3 = sc.nextInt();
        int y3 = sc.nextInt();
        int x4 = sc.nextInt();
        int y4 = sc.nextInt();

        int overlapwirdth = Math.min(x2,x4)-Math.max(x1,x3);
        int overlapheight = Math.min(y2,y4)-Math.max(y1,y3);

        if(overlapwirdth>0 && overlapheight>0){
            System.out.println("Zones Overlap : Yes");
            System.out.println("Overlap Area : " + overlapwirdth*overlapheight + " sq.m");
        } else {
            System.out.println("Zones Overlap : No");
        }
    }
}
