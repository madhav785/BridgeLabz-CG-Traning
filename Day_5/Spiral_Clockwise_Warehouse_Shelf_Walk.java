import java.util.Scanner;
public class Spiral_Clockwise_Warehouse_Shelf_Walk {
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

        int top =0;
        int left =0;
        int right = matrix[0].length-1;
        int bottom = matrix.length-1;
        for(int i=top;i<=bottom;i++){
            for(int j=left;j<=right;j++){
                System.out.print(matrix[i][j]+" ");
            }
            left++;
            for(int j=top+1;j<=bottom;j++){
                System.out.print(matrix[j][right]+" ");
            }
            right--;
            for(int j=right;j>=left;j--){
                System.out.print(matrix[bottom][j]+" ");
            }
            bottom--;
            for(int j=bottom;j>=top+1;j--){
                System.out.print(matrix[j][left-1]+" ");
            }
            top++;
        }
    }
}
