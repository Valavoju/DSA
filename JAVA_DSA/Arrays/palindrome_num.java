

public class palindrome_num {
    public static void main(String[] args){
        checkPalindrome();
    }

    static void checkPalindrome(){
        int num = 121;
        int original = num;
        int r = 0;

        while(num > 0){
            int x = num%10;
            r = r*10 +x;
            num = num/10;
        }
        if(original == r){
            System.out.println("Palindrome");
        }
        else{
            System.out.println("Not a Palindrome");
        }
    }
}
