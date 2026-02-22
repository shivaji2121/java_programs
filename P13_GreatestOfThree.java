public class P13_GreatestOfThree {
    public static void main(String[] args) {
        int a=1000,b=20,c=500;


        //brute force
        int max=Math.max(a, Math.max(b,c));
        System.out.println("max: "+max);

        //optimal approach
        if(a>b && a>c) System.out.println("a is greater");
        else if(b>a && b>c) System.out.println("b is greatest");
        else System.out.println("c is greater");

    }

    
}
