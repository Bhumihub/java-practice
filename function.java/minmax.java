import java.util.Arrays;

public class minmax {
    public static void main(String[] args) {
        int arr[][] = {{1,2,3},{4,5,6},{7,8,9}};
        
        System.out.println(Arrays.toString(min(arr)));
        
        
    }
    public static int[] min(int[][] arr){
        int min = arr[0][0];
        int max = arr[0][0];
        for(int i=0; i< arr.length; i++){
            for(int j=0; j< arr.length; j++){
                if(arr[i][j] < min)  min = arr[i][j];
                if(arr[i][j] > max)  max = arr[i][j];
            }
        }
        return new int[]{min,max};
    }
}