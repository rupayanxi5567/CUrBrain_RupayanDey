package week_7;

public class q23 {
    static void main() {
        int []a = {15};
        int n = a.length;

        int currMin = a[0];
        int globalMin = a[0];

        for(int i=1;i<n;i++){
            currMin = Math.min(a[i],currMin+a[i]);
            globalMin = Math.min(globalMin,currMin);
        }

        System.out.println(globalMin);
    }
}
