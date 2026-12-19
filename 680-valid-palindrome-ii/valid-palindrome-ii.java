class Solution {
    public boolean validPalindrome(String s) {
        for(int i=0, j=s.length()-1; i<j; i++, j--){
            if(s.charAt(i) == s.charAt(j)){
                continue;
            }else{
                String s1 = s.substring(i+1, j+1);
                String s2 = s.substring(i, j);
                return ispalindrome(s1) || ispalindrome(s2);
            }
        }
        return true;
    }

    public static boolean ispalindrome(String s5){
        for(int i=0, j=s5.length()-1; i<j; i++, j--){
            if(s5.charAt(i) != s5.charAt(j)){
                return false;
            }
        }
        return true;
    }
}