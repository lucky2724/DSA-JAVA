package PART_43Binary_Search;

public class BinarySearch {
    public static void main(String[] args) {
        
        int arr[]={1,3,5,7,10,15};
        int target=10;
        int ans=-1;
        int l=0;
        int r=arr.length-1;

       while(l<=r){
        int mid=(l+r)/2;
        if(arr[mid]==target){
            ans=mid;
            break;
        }else if(arr[mid]<target){
            l=mid+1;
        }else{
            r=mid-1;
        }
       }
      
    System.out.println(ans);  
   
    }
    
}
