public class lowwerbound {
    public static void main(String[] args) {
        int arr[]={1,3,4,5};
        int x=4;
        for(int i=0;i<arr.length;i++){
            if(arr[i]==x){
                i=i+1;
               System.out.println(i);
               break;
            }
            else if(arr[i]>x){
                System.out.println(i);
                break;
            }
            
           }
        
        }
       
    }


