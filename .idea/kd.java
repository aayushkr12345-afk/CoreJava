import java.util.Scanner;
class kd{
    public static void main(String[] args){
        Scanner pin = new Scanner(System.in);
        System.out.println("enter the character");
        char gk = pin.next().charAt(0);
        pin.close();
        if((gk =='a') || (gk == 'e') ||(gk == 'o') ||(gk =='i') || (gk=='u')){
            System.out.println("vowels");

        }
        else{
            System.out.println("consotant");
        }
    }
}