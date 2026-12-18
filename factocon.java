 

 class factocon {
    int n;
    int fact;
    factocon(){
        n=5;
        fact=1;
    for(int i=1;i<=5;i++){
        fact=fact*i;
        System.out.println(fact);
    }
    
    
    }
    public static void main(String[] args) {
        factocon obj=new factocon();
    }
}


