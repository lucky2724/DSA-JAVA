package PART_5Methods;

public class arrayReturn {

    public static int[] fun(){
        int arr[]={2,3,4,5};
        return arr;
    }


    public static void main(String[] args) {
       int []lucky=fun();
       for(int i=0;i<lucky.length;i++){
        System.out.println(lucky[i]);
       }

        
    }
    
}
