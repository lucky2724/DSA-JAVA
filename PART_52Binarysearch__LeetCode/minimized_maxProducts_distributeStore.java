package PART_52Binarysearch__LeetCode;

public class minimized_maxProducts_distributeStore {
    public static boolean isPossible(int n,int quant[],int limit){
        for(int i=0;i<quant.length;i++){
            int temp=quant[i]/limit;
            if(quant[i]%limit!=0){
                temp++;
            }
            n-=temp;
            if(n<0){
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args) {
        int arr[]={15,10,10};
        int n=7;
        int l=1;
        int r=Integer.MAX_VALUE;

        while(l<=r){
            int mid=l+(r-l)/2;
            if(isPossible(n, arr, mid)){
                r=mid-1;
            }else{
                l=mid+1;
            }
        }
       System.out.println(l);
        
    }
    
}
