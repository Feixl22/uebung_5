package h3;

import java.util.Arrays;

public class H3_main {
    public static void main(String[] args){
        int[][] einheiten = {
                {50000, 20000, 10000, 5000, 2000, 1000, 500, 200, 100, 50, 20, 10, 5, 2, 1},
                new int[15]
        };
        int input = 6279;

        //************//
        int inputZiffern = Integer.toString(input).length();

        char temp;
        int rest=0;
        int umrundung = 0;
        String inputString = Integer.toString(input);
        for(int i=inputZiffern-1;i>=0;i--){
            temp = inputString.charAt(i);
            rest = Character.getNumericValue(temp);


            if(rest>=5) {
                rest = rest - 5;
                einheiten[1][12-umrundung] = einheiten[1][12-umrundung] + 1;
            } if (rest>=2) {
                while (rest >= 2) {
                    rest = rest - 2;
                    einheiten[1][13-umrundung] = einheiten[1][13-umrundung] + 1;
                }
            } if (rest==1) {
                rest = rest - 1;
                einheiten[1][14-umrundung] = einheiten[1][14-umrundung] + 1;
            }
            umrundung = umrundung + 3;
        }

        System.out.println(rest);
        System.out.println(Arrays.toString(einheiten[0]));
        System.out.println(Arrays.toString(einheiten[1]));
    }
}
