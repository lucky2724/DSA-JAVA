package PART_11TimeComplexity;

public class buySellStocksTIMECOMPLEXITY {
    public static int stock(int[] prices){
        int n=prices.length;
        int profit=0;
        int low=prices[0];
        for(int i=1;i<n;i++){
           int temp=prices[i]-low;

             if(prices[i]<low){
            low=prices[i];
           }
           
           profit= Math.max(temp,profit);


        }
        System.out.println(profit);
        return profit;

    }
    public static void main(String[] args) {
        int []s={7,1,5,6,4};
        stock(s);

        
    }
    
}
