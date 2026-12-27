import java.util.Scanner;
class swap{
    public static void main(String[] args){
        Scanner vs =new Scanner(System.in);
        // int temp;
        System.out.println("enter 1st number:");
        int a =vs.nextInt();
        System.out.println("enter 2st number:");
        int b =vs.nextInt();
        vs.close();
       // temp=a;
        // a=b;
        
        
        // b=temp;
        // System.out.println("the number is "+a+" " +b);
        
        a= a+b;
        b=a-b;
        a=a-b;
        System.out.println("the swap number is :"+a+" "+b);
    }
}