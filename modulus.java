class modulus{
    public static void main(String[] args) {
        int arr[]={1,3,5,3,9,12,15};
        int count=0;
        for(int i=0;i<7;i++){
            if(count%9==0){
                count++;
            }
            
        }
        System.out.println(count);
        
    }
}