class larget{
    public static void main(String[] args){
        int a=5;
        int b=8;
        int c=3;
        if(a>b && a>c){
            System.out.println("largest number:"+a);
        }
        else if(b>a&&b>c){
            System.out.println("largest number:"+b);
        }
        else{
            System.out.println("largest number:"+c);
        }
    }
}