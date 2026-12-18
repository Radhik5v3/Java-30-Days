import java.util.Scanner;
public class arraysca {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the no elements:");
        int n=sc.nextInt();
        int num[]=new int[5];
       
        for( int i=0;i<5;i++){
            num[i]=sc.nextInt();
           
        }
        for(int i=0;i<5;i++){
        System.out.print(num[i]);
        }
    }
    
    
}
