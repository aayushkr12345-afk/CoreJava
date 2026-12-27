package BASICPGM;
import java.util.Scanner;
class cal{
    public static void main(String[] args){
        Scanner gg= new Scanner(System.in);

        System.out.println("enter 1st number");
        int a =gg.nextInt();
        System.out.println("enter 2nd number");
        int b =gg.nextInt(); 
        int c = gg.nextInt();
        gg.close();
        int sum = a+b;
        int diff =a-b;
        int prd =a*b;
        int  divison =a/b;
        switch (c) {
            case 1: System.out.println(sum);
                    break;
            case 2:System.out.println(diff);
                    break;
            case 3:System.out.println((prd));
                    break;
            case 4:System.out.println(divison);
                    break;  
            default:
                System.out.println("wrong");
                break;

        }
    }
}