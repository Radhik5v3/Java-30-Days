public class moveszerostoend {
    public static void main(String[] args) {
        int arr[]={1,0,2,0,3,0};
        int size=arr.length;
        int nz=0;
        int z=0;
     while(nz<size){
            if(arr[nz]!=0){
                int temp=arr[nz];
                arr[nz]=arr[z];
                arr[z]=temp;
               z++;
              nz++;
                
        }
        else{
            nz++;
        }
        
    }
for(int i=0;i<arr.length;i++){
    System.out.println(arr[i]);
}
    
}
}
