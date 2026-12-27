class hello{
    public static void main(String[] args){
        // System.out.println("hello aayush");
        geet(1);
    }
    static void geet(int a){
        if(a>5){
            return ;

        }
        System.out.println("hello java");
        
        geet(a+1);
    }
}