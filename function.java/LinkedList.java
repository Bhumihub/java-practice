import java.util.*;
class Node{
    int info;
    Node link;
}
public class LinkedList{
    static Node start=null;
    public static Scanner s1=new Scanner(System.in);

    public static Node createNode(){
        return new Node();
    }
    public static void insertNode(){
       Node temp=createNode();
       System.out.println("enter any number");
       temp.info=s1.nextInt();
       temp.link=null;

       if(start==null){
        start=temp;
       }else{
        Node t1=start;
        while (t1.link!=null){
            t1=t1.link;
        }
        t1.link=temp;
       }
    }
    public static void deleteNode(){
        if(start == null){
            System.out.println("list is empty");
        }else{
            start=start.link;
        }
    }

    public static void printlist(){
       if(start == null){
        System.out.println("list is empty");
       }else{
        Node t2 = start;
        while(t2!=null){
            System.out.print(t2.info+" ");
            t2=t2.link;
        }
        System.out.println();
       }
    }



    public static void reverseinsertNode(){
        Node temp=createNode();
        System.out.println("enter any number");
        temp.info=s1.nextInt();
        temp.link=null;
 
        if(start==null){
         start=temp;
        }else{
         Node t1=start;
         temp.link=t1;
         start=temp;
    
        }
     }



    public static int menu(){
        System.out.println("1.Add element \n2.Delete element \n3. Print elements \n4.reverse linkedlist \n5.exit");
        System.out.println("enter your choice");
        return s1.nextInt();
    }
    public static void main(String[] args) {
        while(true){
            switch(menu()){
                case 1:insertNode();break;
                case 2:deleteNode();break;
                case 3:printlist();break;
                case 4:reverseinsertNode();break;
                case 5:System.exit(0);
                default:
                System.out.println("invalid choice");
            }
        }
    }
}       



// Q1) reverse the lilnklist
// Q2) create a dobly linkedlist
// Q3) declare a position of linklist 
