package BASICPGM;

import java.util.Scanner;
class calculator{
    public static void main(String[] args){
        Scanner sd=new Scanner(System.in);
        System.out.println("enter 1st number:");
        int a = sd.nextInt();
         System.out.println("enter 2nd number:");
        int b = sd.nextInt();
        sd.close();
        int sum =a+b;
        int diff = a-b;
        int product =a*b;
        int average = (a+b)/2;
        System.out.println("the sum:"+sum);
        System.out.println("the diff"+diff);
        System.out.println("the product:"+product);
        System.out.println("the average:"+average);







    }



}