// public class arr_crt {
//     public static void main(String[] args) {
        
//         int[][] arr = {
//             {1,2,3},
//             {4,5,6},
//             {7,8,9}
//         };
//         for(int i = 0 ; i<arr.length; i++){
//             int sum =0;
//             int col = 0;
            
//             for(int j=0; j<arr.length; j++){
//                 System.out.print(" ");

//                 // System.out.print(arr[i][j]);
//                 sum = sum + arr[i][j];
//                 col = col + arr[j][i];
//             }
//             System.out.println();
//             System.out.println("sum of row is : "+sum);
//             System.out.println("sum of column is : "+col);
//         }

//        }
    
// }


//reverse all elements and find min and max elements
//convert rows into columns and columns into rows
//sum of both diagonls elements
//find center of elements
//while,do while, function, copy the array

import java.util.Scanner;

public class arr_crt {
         public static void main(String[] args){
            
            Scanner scanner = new Scanner(System.in);
            System.out.println("enter number : ");
            int n = scanner.nextInt();
            
            if(n%2!= 0){
                System.out.println("weird");
            }
            else{
                if(n>=2 && n<=5){
                    System.out.println("not weird");
                }
                else if(n>=6 && n<=20){
                    System.out.println("weird");
                }
                else if(n > 20){
                    System.out.println(" not weird");
                }
            }


         }

        }

