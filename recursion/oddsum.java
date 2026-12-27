package recursion;

public class oddsum {
    public static void main(String[] args){
        System.out.println(ee(9));
    }
    static int ee(int a){
        if(a==1){
            return 1;

        }
        return a + ee(a-2);
    }
}
