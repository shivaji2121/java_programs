public class P12_GreatestTwo {
    public static void main(String[] args) {
        float a=10,b=30;
        float max=Math.max(a, b);
        System.out.println("max: "+max);

        if(a>b){
            System.out.println("max: "+a);
        }
        else System.out.println("max: "+b);
    }
    
}
