public class StaticmethodWithNonstaticvariables {
     String name="radhik";
     static void main(){
        System.out.println(name+"name");
     }
     public static void main(String[] args) {
        StaticmethodWithNonstaticvariable obj=new StaticmethodWithNonstaticvariable();
        System.out.println(obj.main);
     }
}
