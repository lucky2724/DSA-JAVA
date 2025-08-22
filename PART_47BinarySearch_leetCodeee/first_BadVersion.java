package PART_47BinarySearch_leetCodeee;

public class first_BadVersion {

    public static boolean isbad(int ind){
        int arr[]={0,0,0,0,0,1,1,1,1};
        if(arr[ind]==1){
            return true;
        }

        return false;
    }
    
    public static void main(String[] args) {
        int n=9;
        int l=0;
        int r=n-1;
        while(l<=r){
            int mid=l+(r-l)/2;
            if(isbad(mid)){
                r=mid-1;
            }else{
                l=mid+1;
            }
        }
        System.out.println(l);  //l position
        
    }
    
}
