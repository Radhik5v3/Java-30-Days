class nested {
    int age;
    void show(){
        System.out.print("radhik sapalapalli"+" $");
    }
    static class b{
        void config(){
            System.out.println("son of S.Murali achari");
        }
    }
    public static void main(String[] args) {
        nested obj=new nested();
        obj.show();
        nested.b obj1=new b();
        obj1.config();
    }
}
