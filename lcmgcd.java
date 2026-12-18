public class lcmgcd {
    public static void main(String[] args) {
        int a=12;
        int b=13;
        int gcd=10;
        int lcm;
        for(int i=1;i<=a&&i<=b;i++){
            if(a%i==0&&b%i==0){
                gcd=i;
            }
        }
            lcm=(a*b)/gcd;
            System.out.println(gcd);
            System.out.println(lcm);
        }
    }
    

