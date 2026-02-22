public class P10_APSeries {
    public static void main(String[] args) {
        int n=10,a=1,d=2;
        //n=no of terms
        //a=first term
        //d=differnece

        // int apSeries=(n/2*(2*a+(n-1)*d));

        System.out.println("ap series: "+apSeries(n,a,d));

        
    }

    public static float apSeries(float nTerms,float start,float diff){

        float ap=(nTerms/2.0f)*(2.0f*start+(nTerms-1.0f)*diff);

        return ap;
    }
    
}
