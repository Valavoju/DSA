package Strings;

public class vowelchecker {
    public static void main(String[] args) {
        
        String str = "afioweoinfdacnaidjafkal";

        int count = 0;

        for(int i=0 ; i < str.length() ; i++){
            char ch = str.charAt(i);
            if(ch == 'a' || ch == 'e' || ch == 'i' || ch == '0' || ch == 'u'){
                count++;
            }
        }
        System.out.println("vowels are : " + count);
    }
}
