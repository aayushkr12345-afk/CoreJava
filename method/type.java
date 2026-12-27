
// TYPES OF METHOD
package method;
// TYPE1 (NO PARAMETER,NO RETURN TYPE)
class type{
    public static void main(String[] args) {
        greet();
       // int x =hello();
        System.out.println(hello());
        all(5);
        // int y =multiply(5,5);
        System.out.println(multiply(5,5));
    }
    static void greet(){
        System.out.println("RAM");
    }

// TYPE2 (NO PARAMETER,RETURN TYPE)
    static int hello(){
        return 10;

            }
// TYPE3 (PARAMETER, NO RETURN TYPE)
            static void all(int a){
                System.out.println(a);
            }

    
// TYPE4 (PARAMETR,RETURN TYPE)
            static int multiply(int a, int b){
                return a*b;
            }
}