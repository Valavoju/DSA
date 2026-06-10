package Strings;

public class reverseOnlyLetters {

    public static void main(String[] args) {
        String s = "a-bC-dEf-ghIj";
        reverseOnlyLetters obj = new reverseOnlyLetters();
        String ans = obj.reverseOnlyLetters(s);
        System.out.println(ans);

    }

    public String reverseOnlyLetters(String s) {
    
        StringBuilder sb = new StringBuilder(s);
        int left = 0;
        int right = sb.length() - 1;

        while(left < right) {
            if(!Character.isLetter(sb.charAt(left))) {
               left = left + 1; 
            }
            else if(!Character.isLetter(sb.charAt(right))) {
                right = right - 1;
            }
            else {
                char temp = sb.charAt(left);
                sb.setCharAt(left,sb.charAt(right));
                sb.setCharAt(right,temp);
                left = left + 1;
                right = right - 1;
            }
        }
        return sb.toString();
    }
}
