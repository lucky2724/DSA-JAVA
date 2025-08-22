package PART_45BinarySearch_3;

public class findFirst_last_element {
    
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

    public static int rightMost(int arr[],int target){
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
        if(r<0){
            return -1;
        }
        if(arr[r]!=target){
            return -1;
        }
        return r;
    }
    public static void main(String[] args) {
        int arr[]={5,7,7,8,8,10};
        int target=8;

        int lm=leftMost(arr, target);
        int rm=rightMost(arr, target);
        int ans[]={lm,rm};

        for(int i=0;i<ans.length;i++){
            System.out.print(ans[i]+" ");
        }
    }
    
}
