public class LongestPalindrome {

    static int expand(String s, int left, int right){
        while(left>= 0 && right< s.length() && s.charAt(left) == s.charAt(right)){
            left--;
            right++;
        }

        return right - left -1;
    }
    static String getLongestPalindrome(String s){
        int start = 0;
        int end = 0;

        for(int i=0; i<s.length(); i++){
            int len1 = expand(s,i,i); //odd
            int len2 = expand(s,i,i+1); //even

            int len  = Math.max(len1, len2);

            if(len > end - start +1){
                start = i - (len-1)/2;
                end = i + len/2;
                end = i+1+(len-1)/2;
            }
        }

        return s.substring(start, end+1);
    }
    public static void main(String[] args) {
        String s = "abc";
        System.out.println(getLongestPalindrome(s));;
    }
}
