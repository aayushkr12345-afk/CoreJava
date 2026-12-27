import java.util.Scanner;
class sumnatural{
    public static void main(String[] args){
        Scanner sa = new Scanner(System.in);
        System.out.println("Enter the number:");
        int num= sa.nextInt();
        int ne =0;
        sa.close();
        for(int i=1;i<=num;i++){
            ne = ne+i;
            // System.out.println("sum of natural number :"+ne);

        }
        System.out.println("sum of natural number :"+ne);
    }
}