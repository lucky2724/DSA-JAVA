package A_PRACTICE_PROBLEMS;



public class numberOfdigits {
    public static void main(String[] args) {
        int n=1230;
        int count =0;
        while(n!=0){
            n=n/10;
            System.out.println(n);
            count+=1;
        }
        System.out.println(count);
      
    }
    
}
