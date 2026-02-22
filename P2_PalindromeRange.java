import java.util.Scanner;
class P2_PalindromeRange{
    public static void main(String...args){
        Scanner obj=new Scanner(System.in);
        System.out.print("Enter starting number: ");
        int start=obj.nextInt();
        System.out.print("Enter ending nmber: ");
        int end=obj.nextInt();

        for(int i=start;i<=end;i++){
            if(checkPalindrome(i)){
                System.out.println(" "+i);
            }

        }
        

    }

    public static boolean checkPalindrome(int n){
        int temp=n,sum=0,r=0;
        while (n>0) {
            r=n%10;
            sum=sum*10+r;
            n=n/10;
        }
        return sum==temp;

    }


}

