package week8;

import java.lang.reflect.Array;
import java.util.Arrays;

public class q30 {
    static void main(String[] args) {
        int [] a = {-4, -1, 0, 3, 10};
        int [] res = helperSortedSquare(a);

        System.out.println(Arrays.toString(res));
    }

    private static int[] helperSortedSquare(int[] a) {
        int [] res = new int[a.length];
        int l=0;
        int r=a.length-1;

        int k=a.length-1;

        while (l<=r){
            if(Math.abs(a[r]) > Math.abs(a[l])){
                res[k] = a[r]*a[r];
                r--;
            }else{
                res[k] = a[l]*a[l];
                l++;
            }
            k--;
        }
        return res;
    }
}
