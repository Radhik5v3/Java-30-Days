package patterns;

public class singleLine {
    public static void main(String[] args) {
        int n=5;
        for(int i=0;i<=n;i++){
            for(int j=0;j<=n;j++){
                if(i-j==0){
                    System.out.println("*");
                }
                else{
                    System.out.println();
                }
            }
        }
    }
    
}
