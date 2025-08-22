package A_PRACTICE_PROBLEMS;

public class min_element {
    public static void main(String[] args) {
        int arr[]={3,4,2,6,7,1,8};
        int min=arr[0];
        int indxmin=0;
        int max=arr[0];
        int indxmax=0;

        for(int i=1;i<arr.length;i++){
            if(arr[i]<min){
                min=arr[i];
                 indxmin=i;
            }else if(arr[i]>max){
                max=arr[i];
                indxmax=i;
            }

        }
       
        System.out.println("min number:"+min);
        System.out.println("min number at index:"+indxmin);

        System.out.println("max number:"+max);
        System.out.println("max number at index:"+indxmax);
      
    }
    
}
