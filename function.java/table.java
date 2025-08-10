public class table {
    int[][] arr = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}}; // 2D array

    public static void main(String[] args) {
        int[][] arr = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}}; // Initialize array
        npattern(arr); // Call function
    }

    public static void npattern(int[][] arr) {
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[0].length; j++) {
                if (j == 0) {
                    System.out.print(arr[i][j] + " "); // Print first column
                } else {
                    System.out.print(" ");
                }

                if (j == i && i != 0 && j != arr.length - 1) {
                    System.out.print(arr[i][j]); // Print diagonal
                } else {
                    System.out.print(" ");
                }

                if (j == arr.length - 1) {
                    System.out.print(arr[i][j]); // Print last column
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println(); // New line after each row
        }
    }
}

