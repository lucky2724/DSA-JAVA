package PART_14BubbleSort;

public class sorting {
    public static void main(String[] args) {
        int arr[]={3,1,7,4,9,6,2,5,8,0};

        int n=arr.length;

        for(int i=0;i<n-1;i++){
            boolean swapped=false;
            for(int j=0;j<n-i-1;j++){
                if(arr[j]>arr[j+1]){
                    int temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                    swapped=true;
                    
                }
                
            }
            if(swapped==false){
                break;
            }
            
        }

        for(int i=0;i<n;i++){
            System.out.print(arr[i]+" ");
        }
        
        
    }
    
}
