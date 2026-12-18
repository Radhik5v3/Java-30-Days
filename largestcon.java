 class largestcon {
    int a,b,c;
    largestcon(){
        a=2;
        b=3;
        c=5;
        if(a<b&&a<c){
            System.out.println(a);
        }
        else if(b<a&&b<c){
            System.out.println(b);
        }
        else{
            System.out.println(c);
        }
    }
    public static void main(String[] args) {
        largestcon obj=new largestcon();
    }
    
}
