package PART_2ArraysLoops;

public class arraysA {
    public static void main(String[] args) {
        int[] arr={3,6,9,12,15,3,3,3};
        int count=0;
        for(int i=0;i<arr.length;i++){
            if (arr[i]==3){
                count+=1;
            }   //for numbers
            
        }
        System.out.println("3 is repeated "+count + " times");


        System.out.println(" ");
        String[] names={"lucky","pandu","hey"};
        for (int i=0;i<names.length;i++){
            System.out.println(names[i]);   //for strings 
        }



      

     
    }
    
}
