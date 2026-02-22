import java.util.Scanner;

class P1_Palindrome{
	public static void main(String...atgs){
		Scanner obj=new Scanner(System.in);

		int n=obj.nextInt();
		if(n<0){
			n=n*-1;
		boolean check=revNum(n);
		if(check) System.out.println("palindrome: "+n*-1);
		else System.out.println("not palindrome: "+n);
		}
		else{
		boolean check=revNum(n);
		if(check) System.out.println("palindrome: "+n);
		else System.out.println("not palindrome: "+n);
		}
		
	}

	public static boolean revNum(int n){
		int sum=0,r=0,temp=n;

		while(n>0){
			r=n%10;
			sum=sum*10+r;
			n=n/10;
		}
		
		if(sum==temp) return true;
		else return false;
	}

}