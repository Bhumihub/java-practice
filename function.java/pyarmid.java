import java.util.Scanner;

public class pyarmid {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int n = sc.nextInt();
        sc.close();

        for (int i = 1; i <= n; i++) {
            // Print spaces
            for (int j = 0; j < n - i - 1; j++) {
                System.out.print(" ");
            }
            // // Print stars with spaces
            for (int k = 1; k <= i; k++) {
                System.out.print(k+" ");
                
            }
            System.out.println();
        }






        //reverse triange   
        // for (int i = n; i >= 1; i--) {
        //     // Print spaces
        //     for (int j = 0; j < n - i - 1; j++) {
        //         System.out.print(" ");
        //     }
        //     // // Print stars with spaces
        //     for (int k = 1; k <= i; k++) {
        //         System.out.print(k+" ");
                
        //     }
        //     System.out.println();
        // }
    }
}

//1,2,3,4 hakeerrank
