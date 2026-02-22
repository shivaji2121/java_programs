public class P6_PerfectNo {
    
    public static void main(String...args){
        int n=8128;//6,28,496,8128
        int sum=0;
        for(int i=1;i<=n/2;i++){
            if(n%i==0){
            sum+=i;
            }
        }

        if(sum==n) System.out.println("perfect number");
        else System.out.println("not perfect no");
    }
}
