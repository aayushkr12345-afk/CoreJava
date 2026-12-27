package recursion;

public class even {
    public static void main(String[] args) {
        num(2);
    }
    static void num(int a){
        if( a>10){
            return ;
        }
        System.out.println(a);
        num (a+2);
    }
}
