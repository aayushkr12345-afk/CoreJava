import java.util.Scanner;
class fibo{
    public static void main(String[] args){
        Scanner yt =new Scanner(System.in);
        System.out.println("Enter the number:");
        int num =yt.nextInt();
        yt.close();
        int a=0;
        int b=1;
        int next;
        for(int i=1;i<=num;i++){
            System.out.println(a);
            next =a+b;
            a=b;
            b=next;
        }

    }
}