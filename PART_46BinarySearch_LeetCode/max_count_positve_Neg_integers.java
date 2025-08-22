package PART_46BinarySearch_LeetCode;

public class max_count_positve_Neg_integers {
    public static int leftMost(int arr[],int target){
        int l=0;
        int r=arr.length-1;

        while(l<=r){
            int mid=l+(r-l)/2; 
            if(arr[mid]>=target){
                r=mid-1;
            }else{
                l=mid+1;
            }
        }
        return l;
    }

    public static void main(String[] args) {

        int arr[]={-5,-3,0,0,1,2,5,6,7,8};

        int neg=leftMost(arr, 0);
        int one=leftMost(arr, 1);
        int pos=arr.length-one;

        System.out.println(Math.max(neg,pos));

    }
    
}
