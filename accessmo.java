
public class accessmo {
    private int a;
    int b=5;
    void access(int a ,int c){
        System.out.println(b);
    }
    public static void main(String[] args) {
        accessmo ac=new accessmo();
        ac.access(5,5);

    }
}