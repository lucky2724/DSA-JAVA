package PART_43Binary_Search;

public class firstBinarySearch {
    public static int  mid(int arr[],int target){
        int l=0;
        int r=arr.length-1;

       while(l<=r){
        int mid=(l+r)/2;
        if(arr[mid]==target){
            return mid;
        }else if(arr[mid]<target){
            l=mid+1;
        }else{
            r=mid-1;
        }
       }
       return -1;
    }
    public static void main(String[] args) {
        int arr[]={1,3,5,7,10,15};
        int target=7;

        int ans=mid(arr, target);
        System.out.println(ans);
        
    }
    
}
