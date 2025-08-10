public class string {
    public static void main(String[] args) {
        String str = "hello";
        String[] str2 = {"hello1 ", "hello2 ", "hello3 "};
        String[][] str3 = {{"hi", "helo"}, {"byee", "hhh"}};
        System.out.println(str3[1][1]);
        System.out.println(str.charAt(4));
        System.out.println(str.toUpperCase()); // Output: HELLO WORLD

        for(int i =0; i<str3.length;i++){
            for(int j= 0; j< str3.length; j++){
                System.out.println(str3[i][j] + " ");
            }
        }

        for(int i=0; i<3; i++){

            System.out.print(str2[i]);
        }
    }
    
}
