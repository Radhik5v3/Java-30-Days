public class ConstructorWiththis {
    String name;
    int age;
    ConstructorWiththis(String name,int age){
            this.name=name;
            this.age=age;
            System.out.println(name+age);
    }
    public static void main(String[] args) {
        ConstructorWiththis obj=new ConstructorWiththis("radhik",19);
    }
}
