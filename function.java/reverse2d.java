import java.util.Scanner;

public class reverse2d {
    public static void main(String[] args) {
    Scanner sc =  new Scanner(System.in);
    System.out.print("Enter number of rows and columns: ");
    int rows = sc.nextInt();
    int cols = sc.nextInt();
    int min = 0;

    int[][] arr = new int[rows][cols];  // Declare 2D array

    // Input elements
    System.out.println("Enter elements of the array:");
    for (int i = 0; i < rows; i++) {
        for (int j = 0; j < cols; j++) {
            arr[i][j] = sc.nextInt();
        }
    }

        
           
        for(int i = arr.length-1; i>=0; i--){
            for(int j = arr.length-1; j>=0; j--){
                System.out.print(" "+arr[i][j]);
                // if(min > arr[i][j]){
                //     min = arr[i][j];2
                // }
                // System.out.println(min);
            }
            System.out.println();

        }
    }
    
}
