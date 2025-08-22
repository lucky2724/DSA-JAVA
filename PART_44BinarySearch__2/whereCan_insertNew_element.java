package PART_44BinarySearch__2;

public class whereCan_insertNew_element {
    public static int bs(int arr[],int target){
        int l=0;
        int r=arr.length-1;

        while(l<=r){
            int mid=l+(r-l)/2;
            
            if(arr[mid]>target){
                r=mid-1;
            }else{
                l=mid+1;
            }
        }
        return  l;    //  same code but change is return l and arr.length-1 ==//
    }
    public static void main(String[] args) {
        int arr[]={1,3,5,7,8,10};
        int target=6;
        int ans=bs(arr, target);
        System.out.println(ans);

    }
    
}
