import java.util.*;
public class P11_GPSeries {
    public static void main(String...arhs){

        double gp=gpSeries(4, 3, 2);
        System.out.println("gp series: "+gp);
    }

    public static double gpSeries(double n,int r,double a){
        double gpSeries=(a*(Math.pow(r, n)-1))/(r-1);
    return gpSeries;
    }
    
}
