package BASICPGM;
import java.util.Scanner;
class fact{
    public static void main(String[] args){
        Scanner tk =new Scanner(System.in);
        System.out.println("enter the number");
        int a=tk.nextInt();
        tk.close();
        int ap =1;
        for(int i=1;i<=a;i++){
            ap =ap*i;
        }
        System.out.println("the factorial:"+ap);

    }
}