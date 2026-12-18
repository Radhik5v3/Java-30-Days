public class methodwithdifferentdatatypes {
   int add(int a,int b){
    return a+b;
   }
   double add(int a,double b,float c){
    return a+b+c;
   }
   float add(int a,int b,int c,int d){
    return a+b+c+d;
   }
   public static void main(String[] args) {
    methodwithdifferentdatatypes obj=new methodwithdifferentdatatypes();
    System.out.println(obj.add(2, 3));
    System.out.println(obj.add(2,5.0,6.66));
    System.out.println(obj.add(9,4,5,7));
   }
}
