package h2;

import java.util.Arrays;

public class H2_main {
    public static void main(String[] args) {
        int n=145635465, digits=2;
        int[] a = new int[9];

        //Ziffern in digits speichern:
        digits = Integer.toString(n).length();

        //Ziffern in a speichern:
        char temp;
        String nString = Integer.toString(n);
        int aLength = a.length-1;
        for(int i=digits-1;i>=0;i--) {
            temp = nString.charAt(i);
            a[aLength] = Character.getNumericValue(temp);
            aLength--;
        }

        System.out.println(digits);
        System.out.println(Arrays.toString(a));
    }
}
