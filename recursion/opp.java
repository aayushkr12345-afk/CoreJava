package recursion;
class opp{
    public static void main(String[] args){
        num(5);
    }
    static void num(int a){
        if(a==0){
            return;
        }
        System.out.println(a);
        num(a-1);
    }
}