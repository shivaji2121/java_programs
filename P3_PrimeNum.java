import java.util.Scanner;
public class P3_PrimeNum {
public static void main(String...arStrings){
    Scanner obj=new Scanner(System.in);

    int n=obj.nextInt();
    if (checkPrime(n)) {
        System.out.println("palindrome");
    }else System.out.println("not palidrome");
   
}
public static boolean checkPrime(int n){
    boolean flag=true;
     for(int i=2;i<n/2;i++){
        if(n%i==0){
            flag=false;
           return flag;
        }
    }
    return true;
}
    
}
