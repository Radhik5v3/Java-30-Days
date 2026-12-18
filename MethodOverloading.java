import java.util.Scanner;
class MethodOverloading {

    int add(){
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
         return a+b;
    }
    public static void main(String[] args) {
       MethodOverloading obj=new MethodOverloading();
       System.out.println( obj.add());
    }
}
