public class code{
    public static void main(String[] args) {
        int [] a = {1,2,3,4,5};
        // int min = 0;
        // int max = 0;
   

        // for(int i = 0; i< a.length; i++){
        //     System.out.println(a[i]+" ");
            
        //     if(min > a[i]){
        //         min = a[i];
        //     }
        //     if(max < a[i]){
        //         max = a[i];
        //     }
        // }
        // System.out.println("minimum value is :"+ min);
        // System.out.println("maximum value is :"+ max);

        //REVERSE THE ARRAY
        // for(int i = 4; i< a.length; i--){
        //     System.out.println(a[i]);
        // } 
        
        //SUM OF NUMBERS IN ARRAY
        int sum= 0;
        for(int i=0; i< a.length; i++){
        
            sum = sum + a[i];
        }
        System.out.println("sum of given array is "+ sum);
        
    }
}