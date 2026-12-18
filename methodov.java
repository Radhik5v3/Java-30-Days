 class methodov {
    void add(int a,int b){
        System.out.println("result of adding two numbers"+(a+b));
    }
    void add(double a,double b){
        System.out.println("result of adding two numbers"+(a+b));
    }
    void add(int a,int b,int c){
        System.out.println("result of adding two numbers"+(a+b+c));
    }
    public static void main(String[] args) {
        methodov obj=new methodov();
        obj.add(10, 20);
        obj.add(54.55, 67.77);
        obj.add(10, 20, 30);
    }
    
}
