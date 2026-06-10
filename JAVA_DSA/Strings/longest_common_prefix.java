package Strings;

public class longest_common_prefix {
    public String longestCommonPrefix(String[] str){
        String prefix = str[0];

        for(int i = 1; i < str.length ; i++){

            while( str[i].indexOf(prefix) != 0){
                prefix = prefix.substring(0 , prefix.length() - 1);

                if(prefix.isEmpty()) return "";

            }
        }
        return prefix;

    }
    public static void main(String[] args){
        longest_common_prefix sol = new longest_common_prefix();
        String[] str = {"flower","flow","flight"};
        String result = sol.longestCommonPrefix(str);
        System.out.println(result);
    }
}
