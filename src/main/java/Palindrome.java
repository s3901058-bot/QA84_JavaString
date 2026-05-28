public class Palindrome {


    public static boolean isPalindrome(String str) {
        for(int i=0,j=str.length()-1;i<j;i++,j--) {
            char ci = str.charAt(i);
            char cj = str.charAt(j);
            if (ci != cj) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args){
        boolean res = isPalindrome("eve");

        System.out.println(res);

    }


}