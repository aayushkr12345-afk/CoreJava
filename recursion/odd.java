package recursion;



public class odd{
    public static void main(String[] args) {
        num(1);
    }
    static void num(int a){
        if( a>10){
            return ;
        }
        System.out.println(a);
        num (a+2);
    }
}

