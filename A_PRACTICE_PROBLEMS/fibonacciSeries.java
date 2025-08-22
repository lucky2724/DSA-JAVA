package A_PRACTICE_PROBLEMS;

public class fibonacciSeries {
    public static void main(String[] args) {
        int n=10;
        int a=0,b=1;
        //MAY BE WRONG ANSWER
        for(int i=0;i<=n;i++){
            System.out.print(a+" ");
            int next=a+b;
            a=b;
            b=next;
        }
    }
    
}
