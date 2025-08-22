package PART_55BinarySearch_Leetcode;

public class maxCandies_allocateTo_K {
    public static boolean isPossible(int arr[],int k,int m){
        
        for(int i=0;i<arr.length;i++){
           
            int temp=arr[i]/m;
            k-=temp;

            if(k<=0){
                return true;
            }
        }
        return false;
    }
    public static void main(String[] args) {
        int arr[]={5,8,6};
        int k=3;

        int l=1;
        int r=Integer.MAX_VALUE;

        while(l<=r){
            int mid=l+(r-l)/2;
            if(isPossible(arr, k, mid)){
                l=mid+1;
            }else{
                r=mid-1;
            }
        }
        System.out.println(r);
    }
    
}
