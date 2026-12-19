package Day_2;
import java.util.*;
public class Quadratic_Equation_Roots_Nature_and_Value_Finder {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        int dis = b*b;
        dis -= 4*a*c;

        if(dis>0){
            int root1 = (-b)+(int)(Math.sqrt(dis));
            root1 /= 2*a;
            int root2 = (-b)-(int)(Math.sqrt(dis));
            root2 /= 2*a;
            System.out.println("Discriminant : "+dis);
            System.out.println("2 Different Roots exist" );
            System.out.println("Root One : "+root1);
            System.out.println("Root Two : "+root2);
            
        }else if(dis == 0){
            int root1 = (-b);
            root1 /= 2*a;
            System.out.println("Discriminant : "+dis);
            System.out.println("1 Roots exist" );
            System.out.println("Root One : "+root1);
            System.out.println("Root Two : -"+root1);
            
        }else{
            System.out.println("Discriminant : "+dis);
            System.out.println("No Root Exist");
        }
    }
}

