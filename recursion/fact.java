package recursion;

public class fact {
    public static void main(String[] args){
        System.out.println(gt(4));
    }
    static int gt(int a){
        if(a==1){
            return 1;

        }
        return a* gt(a-1);
    }
}
