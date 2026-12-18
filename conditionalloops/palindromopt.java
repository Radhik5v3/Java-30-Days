package conditionalloops;

public class palindromopt {
    public static void main(String[] args) {
        String str="MADAM";
        int i=0;j=str.length()-1;
        int temp=0;
        while(i<j){
            if(str.charAt(i)!=str.charAt(j)){
                temp=1;
                break;
            }
            i++;
            j--;
        }
        if(temp==0){
            System.out.println("it is a palidrome");
        }
        else{
            System.out.println("not a palidrome");
        }

    }
    
}
