public class cal {
    public static void main(String[] args) {
        System.out.println("------------simple calculater-----------------");
        System.out.println("addtion");
        System.out.println("substraction");
        System.out.println("multiplication");
        System.out.println("divison");
        int a=7;
        int b=6;
        int choice=1;
        switch(choice){
            case 1:
                System.out.println("addition=" + a+b);
               break;
            case 2:
                System.out.println(+a-b);
                break;
            case 3:
                System.out.println("multiplication="+a*b);
                break;
            case 4:
                System.out.println("divison="+a%b);
                break;
        }
    }
    
}
