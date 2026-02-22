public class P9_SumNatural {
    
    public static void main(String...args){
        int n=50,sum=0;
        // for(int i=1;i<=n;i++){
        // sum=sum+i;
        // }
        // System.out.println("sum of natural number: "+sum);
        System.out.println("sum: "+sumOfNaturalNos(n));
    }

    public static int sumOfNaturalNos(int n){
        int res=(n*(n+1))/2;
        return res;
    }
}
