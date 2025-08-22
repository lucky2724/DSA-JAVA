package A_PRACTICE_PROBLEMS;

public class primeNuumber {
    public static void main(String[] args) {
        int n=8;

        for(int i=2;i<=n;i++){
            if(n%i==0){
                System.out.println(n+" is not a prime number");
                break;
            }else{
                System.out.println(n+" is prime number");
                break;
            }
        }
    }
    
}
