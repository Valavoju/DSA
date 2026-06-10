package Strings;

public class reverseStringII {

    public static void main(String[] args) {
        String s = "abcdefg";
        int k = 2;
        reverseStringII obj = new reverseStringII();
        String ans = obj.reverseStr(s, k);
        System.out.println(ans);
    }


    public String reverseStr(String s, int k) {
        char[] arr = s.toCharArray();
        
        for(int i = 0; i < arr.length; i+=2*k) {
            int left = i;
            int right = Math.min(i + k - 1,arr.length - 1);

            while(left < right) {
                char temp  = arr[left];
                arr[left] = arr[right];
                arr[right] = temp;
                left = left + 1;
                right = right - 1;
            }
        }
        return new String(arr);

    }
}
