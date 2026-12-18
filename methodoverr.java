public class methodoverr {
    int add(int a,int b){
        return a+b;
    }
    double add(int a,double b,int c){
        return a+b+c;
    }
    public static void main(String[] args) {
        methodoverr m=new methodoverr();
     System.out.println(m.add(10,20));
     System.out.println(m.add(10,20.333,30));
    }
}
