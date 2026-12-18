public class ConstructorOverloading {
    String name;
    int age;
    ConstructorOverloading(){
        name="radhiik";
        age=19;
         System.out.println(name+age);
    }  
     ConstructorOverloading(String name,int age){
        
         System.out.println(name+age);
    } 
    public static void main(String[] args) {
         ConstructorOverloading obj=new  ConstructorOverloading();
          ConstructorOverloading obj2=new  ConstructorOverloading("radhik",19);
}
}
