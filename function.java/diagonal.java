

// public class diagonal {
//     public static void main(String[] args) {
//         int[][] arr = {{1,2,3},{4,5,6},{7,8,9}};
//         //sum of diagonals element of 2d array
//         //both primary and secondary diagonals
//         int sum = 0;
//         int n = arr.length;
//         int add = 0;
//         for(int i=0; i< arr.length;i++){

//             add += arr[i][n - 1 - i];     //formula ti find the secondray diagonal element

//             for(int j=0; j< arr.length; j++){
//                 if(i==j || i==j){
//                     System.out.println(arr[i][j]);
//                     sum = sum+arr[i][j];       //sum of primary elements of diagonals
//                 }
//                 // System.out.println(sum);
//             }
//         }
//         System.out.println(sum);
//         System.out.println(add);
//     }
   
    
// }

//convert rows into columns and columns into rows
public class diagonal {
    public static void main(String[] args) {
        int[][] arr = {{1,2,3},{4,5,6},{7,8,9}};
        int rows=arr.length;
        int col = arr[0].length;
        // int n = arr.length;
        int[][] transpose = new int[col][rows];
        for(int  i=0; i< rows ; i++ ){
            for(int j = 0; j< col ;j++){
                transpose [j][i] = arr [i][j];
                // System.out.println(arr[i][2-i]);
            }
           
        }
        System.out.println("Transposed Matrix:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < col; j++) {
                System.out.print(transpose[i][j] + " ");
            }
            System.out.println();
        }
    }
}
