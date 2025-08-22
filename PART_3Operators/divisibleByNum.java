package PART_3Operators;

public class divisibleByNum {
    public static void main(String[] args) {
        int arr[] ={3,6,2,5,2,9,12,15,18};

        int count=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]%3==0 || arr[i]%2==0){
               // System.out.println("num "+i+":"+arr[i]);
                count++;
                
            }
        }
        System.out.println(count);
        
        
    }
    
}
