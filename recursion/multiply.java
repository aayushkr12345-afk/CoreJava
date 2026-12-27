package recursion;

public class multiply {
    
   
    public static void main(String[] args) {
        // num(1);
        System.out.println(num(5));
    }
    static int num(int a){
        if(a==1){
            return 1;  
    }
    return a * num(a-1);

}

}
