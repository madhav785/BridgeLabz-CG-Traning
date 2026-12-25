import java.util.Scanner;
public class Grid_90_Degree_Clockwise_Floor_Plan_Rotator {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int[][] matrix = new int[3][3];
        for(int i =0;i<matrix.length;i++){
            for(int j =0;j<matrix[0].length;j++){
                matrix[i][j]=sc.nextInt();
            }
        }
        int[][] new_matrix = new int[3][3];
        int row= matrix.length;

        for(int i =0;i<row;i++){
            for(int j =0;j<row;j++){
                new_matrix[j][row-1-i]=matrix[i][j];
            }
        }

        for(int i =0;i<row;i++){
            for(int j =0;j<row;j++){
                System.out.print(new_matrix[i][j]+" ");
            }
            System.out.println();
        }
    }
}
