import java.util.Scanner;
public class Terrain_Map_Saddle_Point_Lookout_Spotter {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int[][] matrix = new int[3][3];
        for(int i =0;i<matrix.length;i++){
            for(int j =0;j<matrix[0].length;j++){
                matrix[i][j]=sc.nextInt();
            }
        }
        for(int i =0;i<matrix.length;i++){
            for(int j =0;j<matrix[0].length;j++){
                System.out.print(matrix[i][j]+" ");
            }
            System.out.println();
        }
        for(int i =0;i<matrix.length;i++){
            for(int j =0;j<matrix[0].length;j++){
                int current = matrix[i][j];
                boolean isSaddlePoint = true;
                // Check row
                for(int k =0;k<matrix[0].length;k++){
                    if(matrix[i][k] > current){
                        isSaddlePoint = false;
                        break;
                    }
                }
                // Check column
                for(int k =0;k<matrix.length;k++){
                    if(matrix[k][j] < current){
                        isSaddlePoint = false;
                        break;
                    }
                }
                if(isSaddlePoint){
                    System.out.println("Saddle Point found at: (" + i + ", " + j + ") with value: " + current);
                }
            }
        }
    }
}
