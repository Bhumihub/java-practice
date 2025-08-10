public class diamond {
    public static void main(String[] args) {
         pattern(5);
        //  System.out.println(pattern(5));
       
    }
    static void pattern(int n){
            for(int row =1; row< 2*n; row++){
                int c = row > n? 2*n-row : row;
                for(int space =0; space < n-c; space++){
                    System.out.print(" ");
                }
                for(int col= c; col>1;col--){
                    System.out.print(col+" ");
                }
                System.out.println();
            }


            //hollow square

            for(int i =1; i<=n; i++){
                for(int j =1;j<=n; j++){
                    if(i==1 || j==1 || i==n || j==n){
                        System.out.print("* ");
                    }else{
                        System.out.print("  ");
                    }
                }
                System.out.println();
            }


            // cross starss
            for(int i =1; i<=n; i++){
                for(int j =1;j<=n; j++){
                    if(i + j == n + 1  || i == j ){
                        System.out.print("*");
                    }else{
                        System.out.print(" ");
                    }
                }  
                System.out.println();
            }
    }
}
