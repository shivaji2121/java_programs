public class P16_MaxMinOfDigits {
    public static void main(String[] args) {
        int n=1276; 
        int max_digit=0;
        int min_digit=9;

        while (n>0) {
          int digit=n%10;
            if(digit > max_digit) max_digit=digit;
            if(digit < min_digit) min_digit=digit;
            n=n/10;
        }
        System.out.println("max: "+max_digit);
        System.out.println("minx: "+min_digit);
    }
    
}
