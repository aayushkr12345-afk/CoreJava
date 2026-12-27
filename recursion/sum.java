package recursion;

public class sum {
   
    public static void main(String[] args) {
        // num(1);
        System.out.println(num(5));
    }
    static int num(int a){
        if(a==0){
            return 0;  
    }
    return a + num(a-1);

}

}
