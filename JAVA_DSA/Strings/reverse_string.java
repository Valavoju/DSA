package Strings;

public class reverse_string {
    
    public static void main(String[] args){
        String str = "Hello";
        String ans = reverseString(str);
        System.out.println(ans);
    }

    static String reverseString(String str){
        char[] arr = str.toCharArray();
        int i = 0;
        int j = arr.length - 1;

        while(i < j){
            char temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++;
            j--;
        }
        return new String(arr);
    }
}
