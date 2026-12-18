package firstjavacode;
public class fabinocci {
    public static void main(String[] args) {
        int k,a=1,b=1;
        k=0;
        System.out.println("1   1");
        while(k<20){
            k=a+b;
            System.out.println(k);
            a=b;
            b=k;
        }
       

    }
    
}
