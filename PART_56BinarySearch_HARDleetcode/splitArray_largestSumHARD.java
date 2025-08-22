package PART_56BinarySearch_HARDleetcode;

public class splitArray_largestSumHARD {
    public static boolean isPossible(int arr[],int k,int mid){
        int temp=0;
        k--;
        for(int i=0;i<arr.length;i++){
            if(arr[i]>mid){
                return false;
            }

            if(arr[i]+temp>mid){
                k--;
                temp=0;
            }

            temp+=arr[i];

            if(k<0){
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args) {
        int arr[]={7,2,5,10,8};
        int k=2;

        int l=0;
        int r=Integer.MAX_VALUE;

        while(l<=r){
            int mid=l+(r-l)/2;
            if(isPossible(arr, k, mid)){
                r=mid-1;
            }else{
                l=mid+1;
            }
        }

        System.out.println(l);
      
    }
    
}
