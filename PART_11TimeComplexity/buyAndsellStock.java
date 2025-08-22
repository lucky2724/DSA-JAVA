package PART_11TimeComplexity;

public class buyAndsellStock {
    public static int stocks(int[] prices) {
        int n=prices.length;
        int profit=0;
        for(int i=0;i<n-1;i++){
            for(int j=i+1;j<n;j++){
                int temp=prices[j]-prices[i];
                profit=Math.max(temp,profit);
            }
        }
        if(profit<0){
            return 0;
        }else{
            return profit;
        }
        

    }
    public static void main(String[] args) {
        int []s={7,1,5,3,6,4};
        System.out.println(stocks(s));
        
    }
    
}
