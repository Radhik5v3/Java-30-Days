public class patttern {
     public static void main(String[] args) {
         int n = 4;

for(int i = 0; i < n; i++) {
    for(int j = 0; j < 2*n-1; j++) {

        if(i == 0 || j <= n-i-1 || j >= n+i-1) {
            System.out.print("* ");
        } else {
            System.out.print("  ");
        }
    }
    System.out.println();
}
     }
    }   