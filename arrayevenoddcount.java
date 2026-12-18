public class arrayevenoddcount {
    public static void main(String[] args) {
        int arr[]={1,2,7,8,9,11,12,14};
        int evencount=0;
        int oddcount=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]%2==0){
              
              
                evencount++;
            }
            else{
                
                oddcount++;
            }
        }
        System.out.println("even no are"+evencount);
        System.out.println("odd no are "+oddcount);
    }
}
