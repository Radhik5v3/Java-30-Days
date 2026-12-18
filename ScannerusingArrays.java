import java.util.* 
public class ScannerusingArrays {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the array elements:");
      String n=sc.next();
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.next();
        }
        System.out.println(arr[i]);
       
    }
}
