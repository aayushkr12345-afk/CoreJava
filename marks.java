import java.util.Scanner;
class marks{
    public static void main(String[] args){
        Scanner td = new Scanner(System.in);
        System.out.println("enter marks:");
        int marks =td.nextInt();
        td.close();
        if(marks>90 && marks<=100){
            System.out.println("A+");
        }
        else if(marks>75 && marks<=90){
            System.out.println("B");
        }
        else if(marks>60 && marks<=75){
            System.out.println("C");
        }
        else{
            System.out.println("F");
        }
    }
}