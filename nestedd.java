 class nestedd {
    int age;
    String name;
    void show(){
        age=19;
        name="radhik sapalapalli";
        System.out.print("age:"+age+"      ");
        System.out.println("name:"+name);

    }
    static class nest{
        int marks;
        int aadarno;
        void config(){
            marks=99;
            aadarno=904998998;
            System.out.println("Marks"+marks);
            System.out.println("aadar no"+aadarno);
        }
    }
    public static void main(String[] args) {
        nestedd obj=new nestedd();
        obj.show();
        nestedd.nest obj1=new nest();
        obj1.config();
    }
    
}
