package PART_45BinarySearch_3;

public class target_leftMost {
    public static int leftMost(int arr[],int target){
        int l=0;
        int r=arr.length-1;
        while (l<=r) {
            int mid=l+(r-l)/2;
            if(arr[mid]>=target){
                r=mid-1;
            }else{
                l=mid+1;
            }
        }

        if(l>=arr.length){
            return -1;
        }
        if(arr[l]!=target){
            return -1;
        }
        return l;
    }
    public static void main(String[] args) {
        int arr[]={1,2,3,3,3,3,5};
        int target=3;
        System.out.println(leftMost(arr, target));
    }
    
}
