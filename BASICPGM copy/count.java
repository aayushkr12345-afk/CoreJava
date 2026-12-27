package BASICPGM;
import java.util.Scanner;

import javax.sound.sampled.SourceDataLine;
class count{
    public static void main(String[] args){
        Scanner tr= new Scanner(System.in);
        System.out.println("Enter the number:");
        int num =tr.nextInt();
        // Scanner ty= new Scanner(System.in);
        // System.out.println("Enter 2nd number:");
        // int cid =ty.nextInt();
        tr.close();
        int i=1;
        int count =0;
        int ggb;
        while(i<=num){
              ggb=num%10;
             count++;
            //  int ok =gk%10;
             

            System.out.println(count);
            
        }
        
    }
}