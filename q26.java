package week8;

import java.util.Arrays;

public class q26 {
    static void main() {
        int [] a = {2,1};
        helperMoveOddAndEven(a);
        System.out.println(Arrays.toString(a));
    }

    private static void helperMoveOddAndEven(int[] a) {
        int l=0;
        int n=a.length;
        int r=n-1;

        while (l<r){
            while (l<r && a[r] % 2 != 0){
                r--;
            }

            while (l<r && a[l] % 2 == 0){
                l++;
            }

            if(l<r){
                int tep = a[l];
                a[l]=a[r];
                a[r]=tep;

                l++;
                r--;
            }
        }
    }
}
