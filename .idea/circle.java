import java.util.Scanner;
class circle{
    public static void main(String[] args){
        Scanner radius = new Scanner(System.in);
        System.out.println("enter the radius:");
        // radius.close();
        float rad = radius.nextFloat();
        radius.close();
        float area = 3.14f*rad*rad;
        float cir = (2*3.14f)*rad;
        System.out.println("area: "+area);
        System.out.println("circumference:"+cir);

    }
}