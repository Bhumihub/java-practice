import java.util.*;
public class bits {
    public static void main(String[] args) {
        Scanner Sc = new Scanner(System.in);
        int opper = Sc.nextInt();
        int n = 5;
        int pos = 1;
        int bitmask = 1<<pos;

        if(opper == 0){
            int newnumber = ~(bitmask) & n;
            System.out.println(newnumber);
        
        }else{
            int newnumber = bitmask | n;
            System.out.println(newnumber);
        }
        
    }

    
}
