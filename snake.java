public class snake {
    public static void main(String[] args) {
        int n=10;
        for(int i=0;i<=n;i++){
            for(int j=0;j<=n;j++){
                if(i==n-1){
                    System.out.println("*");
                }
                else{
                    System.out.println(" ");
                }
            }
            System.out.println();
        }
}
}
