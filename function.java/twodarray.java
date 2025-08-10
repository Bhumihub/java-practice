
import java.util.*;

public class twodarray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int rows = sc.nextInt();
        int colm = sc.nextInt();

        int[][] number= new int[rows][colm];

        //input
        //outer loop for rows
        for(int i =0 ; i<rows; i++){
            //inner loop for columns 
            for(int j =0; j<colm ; j++){
                number[i][j]=sc.nextInt();
            }
        }
        //output
        /*for(int i=0; i<rows; i++){
            for(int j=0; j<colm; j++){
                System.out.print(number[i][j] + " ");
            }
            System.out.println();
        }*/
        int x = sc.nextInt();
        for (int i=0 ;i<rows;i++){
            for(int j=0; j<colm ;j++){
                if(number[i][j]==x){
                    System.out.println("x found at location(" + i + ", " + j +")");
                }
            }
        }
    }
}
    

