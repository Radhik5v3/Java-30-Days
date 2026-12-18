public class rearrangeelementswithsign {
    public static void main(String[] args) {
        int nums[]={2,-1,-2,4,};
        int arr[]=new int [nums.length]; 
        int positive=0;
        int negative=1;
        for(int i=0;i<nums.length;i++){
            if(nums[i]>0){
                arr[positive]=nums[i];
                positive+=2;
            }
            if(nums[i]<0){
                arr[negative]=nums[i];
                negative+=2;
            }
        }
        for(int i=0;i<arr.length;i++){
        System.out.print(arr[i]+" ");
        }
    }
}
