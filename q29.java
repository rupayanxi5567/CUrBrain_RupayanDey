package week8;

public class q29 {
    static void main(String[] args) {
        String s = "abc";
        String t = "ahbgdc";

        System.out.println(helperClickstream(s,t));;
    }

    private static boolean helperClickstream(String s, String t) {
        int l=0;
        int r=0;

        int n=s.length();
        int m=t.length();

        while (l<n && r<m){
            if(s.charAt(l) == t.charAt(r)){
                l++;
            }
            r++;
        }
        return l==n;
    }
}
