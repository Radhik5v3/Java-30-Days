 class superr {
    void robo(){
        System.out.println("robo");
    }
}
    class derived extends superr{
       void robo(){
        System.out.println("robos");
       }
       void display(){
        robo();
       super.robo();
       }
    }
    public class into{
    public static void main(String[] args) {
     derived se=new derived();
       se.display();
    }
}
    
