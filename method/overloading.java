package method;
class overloading{
    public static void main(String[] args){
        int x =add(5,7);
        System.out.println(x);
        int y =add(5,6,7);
        System.out.println(y);

    }
    static int add(int a, int b){
        return a+b;
    }
    static int add(int a, int b ,int c){
        return a*b*c;
    }
}