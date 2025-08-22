package PART_38Concepts_slidingWindow;

public class ArraysEquals {
    public static boolean fun(int[] a,int[] b){
        for(int i=0;i<a.length;i++){
            if(a[i]!=b[i]){
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        int a[]={1,2,3,4};
        int b[]={1,2,4
            ,4};
        System.out.println(fun(a,b));
    }

    
}
