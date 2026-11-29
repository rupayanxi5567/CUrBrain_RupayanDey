package week_7;

import java.util.Arrays;

public class q25 {
    static void main() {
        int []a={1,3,5,9};
        int x=8;
        System.out.println(Arrays.toString(helper(a, x)));

    }

    public static int[] helper(int[] a,int x){
        int n = a.length;
        int l=0;
        int r=n-1;

        int mn=Integer.MAX_VALUE;
        int s=0;
        int d=0;

        int []res=new int[2];

        while (l<r){
            s = a[l]+a[r];
            d=Math.abs(x-s);

            if(d==0){
                res[0]=a[l];
                res[1]=a[r];
                return res;
            }

            if(d<mn){
                mn=d;
                res[0]=a[l];
                res[1]=a[r];
            }
            if(x>s){
                l++;
            }else{
                r--;
            }
        }
        return res;
    }
}
