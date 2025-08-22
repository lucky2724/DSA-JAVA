package PART_8NestedDoubleforloops;
public class highestRakhiis {
    public static void main(String[] args) {
        int arr[]={5,8,7,33,50,15,20,35};
        int highest=arr[0];
        for(int i=0;i<arr.length;i++){
            if(arr[i]>highest){
               highest=arr[i] ;
            }
        }
        System.out.println(highest);
        
    }
    
}
