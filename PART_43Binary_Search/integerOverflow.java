package PART_43Binary_Search;

public class integerOverflow {
    public static void main(String[] args) {
    
        int l=Integer.MAX_VALUE;
        int r=23123;

        int mid=(l+r)/2;
        System.out.println(mid);

        int mid2=l+(r-l)/2;    //Thix is integer overflow s==>
        System.out.println(mid2);


    }
    
}
