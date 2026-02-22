public class P15_ReverseDigits {
    public static void main(String[] args) {
        
        int n=1234,sum=0,r=0;
        int temp=n;
        while (n>0) {
            r=n%10;
            sum=sum*10+r;
            n=n/10;
        }
        System.out.println("reversed no: "+sum);
    }
}
