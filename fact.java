class fact {
    int n=5;
    int fact=1;
    void facto(){
        for(int i=1;i<=n;i++){
            fact=fact*i;
        }
        System.out.println("fact of 5"+fact);

    }
    public static void main(String[] args) {
        fact fa=new fact();
        fa.facto();
    }
    
}
