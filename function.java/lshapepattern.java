

public class lshapepattern {
    public static void main(String[] args) {
    //    Scanner sc = new Scanner(System.in);
    //    int n = sc.nextInt();
    int[][] arr = {{1,2,3},{4,5,6},{7,8,9}};
    int n = arr.length;
       
    for (int i = 0; i < n; i++) {
        System.out.println(arr[i][0]);
    }

    // Print last row (excluding the first column element to avoid duplication)
    for (int j = 1; j < n; j++) {
        System.out.print(arr[n - 1][j] + " ");
    }
    //    sc.close();
    
            
    // for(int i = 0; i < n ; i++){
    //     System.out.print("*");

    //     for(int j = 1; j< n-1 ; j++){
    //         if(i == j){
    //             System.out.print("*");
    //         }else {
    //             System.out.print(" ");

    //         }
    //     }
    //     // if (i == 1) {
    //     //     System.out.print("*"); // Extra '*' in the first row
    //     // }
    //     System.out.println("*");
    // }

    
        }
    }
    

