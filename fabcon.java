class fabcon {
    int a,b,k;
    fabcon(){
        a=1;b=1;k=0;
        System.out.println("  ");
        while(k<15){
            k=a+b;
            System.out.println(k);
        a=b;
        b=k;
        }
    }

    public static void main(String[] args) {
        fabcon obj=new fabcon();
    }
    
}
