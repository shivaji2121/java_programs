import java.util.Scanner;;
public class P4_PrimeRane {
    public static void main(String[]args){
        Scanner obj=new Scanner(System.in);
        int start=obj.nextInt();
        int end=obj.nextInt();

        for(int i=start;i<=end;i++){
            if(checkPrime(i)){
                System.out.print(" "+i);
            }
        }
    }

    public static boolean checkPrime(int n){
        for(int i=2;i<n/2;i++){
            if(n%i==0){
                return false;
            }
        }

        return true;
    }
    
}
