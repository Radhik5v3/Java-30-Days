public class Constructor {
    String name;
    int age;
    Constructor(){
        name="radhik";
        age=19;
        System.out.println("name "+ name +"  age "+ age );
    }
    public static void main(String[] args) {
        Constructor obj=new Constructor();
    }
}
