package recursion;

public class evensum {
    public static void main(String[] args){
        System.out.println(ee(10));
    }
    static int ee(int a){
        if(a==2){
            return 2;

        }
        return a + ee(a-2);
    }
}
