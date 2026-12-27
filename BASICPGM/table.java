import java.util.Scanner;
class table{
    public static void main(String[] args){
        Scanner sh = new Scanner(System.in);
        System.out.print("enter the number");
        int a = sh.nextInt();
        sh.close();
        int kd;
        for(int i=1;i<=10;i++){
             kd=a*i;
             System.out.println(a+"X"+i +"="+kd);
        }
       
    }
}