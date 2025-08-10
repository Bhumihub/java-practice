public class Nshape {
    public static void main(String[] args) {
        int n = 7; // height of the N

        for (int i = 0; i < n; i++) {
            // First column
            System.out.print("*");

            // Middle spaces and diagonal
            for (int j = 0; j < n; j++) {
                if (j == i) {
                    System.out.print("*"); // Diagonal part
                } else {
                    System.out.print(" ");
                }
            }

            // Last column
            System.out.print("*");

            // Move to the next line
            System.out.println();
        }
    }
}
