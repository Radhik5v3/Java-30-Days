public class inher {
    int x;
    void getx(){
        x=100;
        System.out.println("x value="+x);
    }
}

    class two extends inher{
        int y,total;
        void gety(){
            y=200;
            System.out.println("y value="+y);
        }
        void sum(){
            total=x+y;
            System.out.println(total);
            
        }

        public static void main(String[] args) {
            two obj=new two();  //we to take the extended sub class becoz of the it is is inheritanos of the class thats yy!!
            obj.getx();
            obj.gety();
            obj.sum();
        }
    
    
    }
    

