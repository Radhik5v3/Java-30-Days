public class binarysearch {
int nums[]={1,2,3,4,9,5};
int target=9;
     public int searchInsert() {
        int i=0;
        int j=nums.length-1;
        while(i<=j){
            int mid=i+(j-i)/2;
            if(nums[mid]==target){
                return mid;
            }
            else if(nums[mid]<target){
                i=mid+1;
            }
            else {
                j=mid-1;
            }
        }
        return i;
    public static void main(String[] args) {
        binarysearch obj=new binarysearch();
        obj.searchInsert();
    }
   
}
}
