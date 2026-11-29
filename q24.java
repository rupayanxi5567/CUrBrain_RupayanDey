package week_7;

public class q24 {
    static void main() {
        int []a={2,1,3,2,4,3};

        int counter=0;
        int sum=0;
        int mn=Integer.MAX_VALUE;

        int n=a.length;
        int l=0;

        int x=7;

        for(int i=0;i<n;i++){
            sum=sum+a[i];
            counter++;
            while (sum>=x){
                mn = Math.min(mn,counter);
                sum-=a[l];
                l++;
                counter--;
            }
        }
        System.out.println(mn==Integer.MAX_VALUE ? 0 : mn);
    }
}
