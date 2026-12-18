public class strongnum {
    public static void main(String[] args) {
        int num=145;
        int org=num;
        int temp=num;
        int sum=0;
        while(temp>0){
            int digit=num%10;
            int fact=1;
            for(int i=1;i<num;i++){
            fact=fact*i;
            }
            sum += fact; 
            temp /= 10; 
        }
          if (sum == org) {
            System.out.println(org + " is a Strong Number.");
        } else {
            System.out.println(org + " is not a Strong Number.");
         
    }
}
}
