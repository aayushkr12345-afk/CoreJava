package BASICPGM;
import java.util.Scanner;
class check{
    public static void main(String[] args){
        Scanner ed =new Scanner(System.in);
        System.out.println("enter the number");
        int num = ed.nextInt();
        ed.close();
        if(num%2==0){
            System.out.println("number is even: "+num);
        }
        else{
            System.out.println("number is odd: "+num);
        }

    }




}