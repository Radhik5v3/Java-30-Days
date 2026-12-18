import java.util.Scanner;
public class areasca {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the length:");
        int length=sc.nextInt();
       System.out.println("enter the breath:");
        int breath=sc.nextInt();
        int Area=length*breath;
        System.out.println("area"+Area);
    }

    
}
