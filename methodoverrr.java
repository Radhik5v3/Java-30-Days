public class methodoverrr {
    void show(int a,char b){
        System.out.println(a+" .  "+b);
    }
    void show(char a,int b){
        System.out.println(a+"   "+b);
    }
    public static void main(String[] args) {
        methodoverrr m=new methodoverrr();
        m.show(100,'r');
        m.show('j',100);
    }
}
