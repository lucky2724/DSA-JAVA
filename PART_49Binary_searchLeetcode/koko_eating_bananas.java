package PART_49Binary_searchLeetcode;

public class koko_eating_bananas {
    public static boolean isEat(int arr[],int h,int k){
        for(int i=0;i<arr.length;i++){
            int val=arr[i]/k;
            if(arr[i]%k!=0){
                val++;
            }
            h-=val;
            if(h<0){
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args) {
        int arr[]={30,11,23,4,20};
        int h=5;

        int l=1;
        int r=Integer.MAX_VALUE;

        while(l<=r){
            int mid=l+(r-l)/2;

            if(isEat(arr, h, mid)){
                r=mid-1;
            }else{
                l=mid+1;
            }
        }
       System.out.println(l);
    }
    
}
