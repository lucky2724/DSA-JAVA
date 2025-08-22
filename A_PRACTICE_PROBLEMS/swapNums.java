package A_PRACTICE_PROBLEMS;

public class swapNums {
    public static void main(String[] args) {
        int a=50;
        int b=40;
        //int temp=a;
        //a=b;
        //b=temp;

        a=a+b;
        b=a-b;
        a=a-b;

        System.err.println("a:"+a);
        System.out.println("b:"+b);
    }
    
}
