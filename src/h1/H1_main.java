package h1;

import java.util.Arrays;

public class H1_main {
    public static void main(String[] args) {
        int[] array = {1,2,3,4,5};

        int temp;
        for(int i = 0; i<array.length/2;i++){
            temp = array[i];

            array[i] = array[array.length-1-i];
            array[array.length-1-i] = temp;

        }
        System.out.println(Arrays.toString(array));
    }
}
