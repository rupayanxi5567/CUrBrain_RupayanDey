package week8;

public class q27 {
    static void main(String[] args) {
        int [] a={5,10,15,20,25};
        int x=35;
        System.out.println(helperBookBudget(a,x));;
    }

    private static boolean helperBookBudget(int[] a, int x) {
        int l=0;
        int r=a.length-1;

        while (l<r){
            int sum=a[l]+a[r];
            if(x==sum){
                return true;
            }else if(x<sum){
                r--;
            }else{
                l++;
            }
        }
        return false;
    }
}
