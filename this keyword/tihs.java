 import java.lang.*;
 class tihs  {
    int x,y,total;
    void add(int x,int y){
        this.x=x;
        this.y=y;
        total=x+y;
        System.out.println(total);
    }
    public static void main(String[] args) {
        tihs obj=new tihs();
        obj.add(10, 20);
    }
    
    
}
