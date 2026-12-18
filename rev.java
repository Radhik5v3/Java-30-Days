 class rev {
    int n=1234;
    int reverse=0;
    void reverse(){
        while(n!=0){
            int digit=n%10;
            reverse=reverse*10+digit;
            n=n/10;
            System.out.println(reverse);
        }
    }
    public static void main(String[] args) {
        
        rev re=new rev();
        re.reverse();
    }
    
}
