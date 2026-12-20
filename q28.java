package week8;

public class q28 {
    static void main(String[] args) {
        String s = "N.S-E,S-N";
        System.out.println(helperDrone(s));;
    }

    private static boolean helperDrone(String s) {
        int l=0;
        int r=s.length()-1;

        while (l<r){
            while (l<r && s.charAt(l) == ',' || s.charAt(l) == '.' || s.charAt(l) == '-'){
                l++;
            }

            while (l<r && s.charAt(r) == ',' || s.charAt(r) == '.' || s.charAt(r) == '-'){
                r--;
            }

            if(s.charAt(l) != s.charAt(r)){
                return false;
            }
            l++;
            r--;
        }
        return true;
    }

}
