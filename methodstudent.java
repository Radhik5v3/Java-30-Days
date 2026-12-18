public class methodstudent {
    void student(int a,double b){
        System.out.println(a+"    "+b);
    }
    void  student(double b,char a){
        System.out.println(b+"  "+a);


    }
    void student(int a,int b,double c){
        System.out.println(a+""+b+""+c);
    }
    public static void main(String[] args) {
        methodstudent s=new methodstudent();
        s.student(20.33, 'r');
        s.student(109, 783655);
        s.student(10,54,6350);
    }
}
