class Solution {
    static int len;
    static String finalstr;
    public static void ispalin(String s1){
        for(int i=0, j=s1.length()-1; i<j; i++, j--){
            if(s1.charAt(i) != s1.charAt(j)){
                return;
            }
        }
        int len1 = s1.length();
        if(len < len1){
            finalstr = s1;
            len = len1;
        }
    }
    public String longestPalindrome(String s) {
        finalstr = "";
        len = 0;
        int n = s.length();
        for (int i = 0; i < n; i++) {
            for (int j = i+1; j <= n; j++) {
                String s1 = s.substring(i, j);
                ispalin(s1);
            }
        }

        return finalstr;
    }
}