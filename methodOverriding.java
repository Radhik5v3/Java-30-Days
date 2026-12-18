class Animal{
     void sound(){
        System.out.println("Animal");
    }
}
class Dog extends Animal{
    static void sound(){
        System.out.println("Dog");
    }
}



public class methodOverriding {
   public static void main(String[] args) {
Animal m=new Animal();
     m.sound();
   } 
}
