public class P5_Armstrong {
    public static void main(String ...arStrings){
        int n=370,sum=0,r=0;
        int temp=n;
        int countNos=count(n);
        

        
        while (n>0) {
            r=n%10;
            sum=sum+power(r, countNos);
            n=n/10;
        }
        System.out.println(sum);
        if(sum==temp) System.out.println("atmstrong number");
        else System.out.println("not armstrong no");
    }

    public static int count(int n){
        int i=0,count=0;
        while (n>0) {
            count=n%10;
            n=n/10;
            i++;
        }
        return i;
    }
public static int power(int no,int count){
    int result=1;
    for(int i=0;i<count;i++){
        result=result*no;
    }
    System.out.println(result);
    return result;
}


}
