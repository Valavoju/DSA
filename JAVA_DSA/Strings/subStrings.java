package Strings;

public class subStrings {
    public static void main(String[] args){
        String s = "gopi";
        // System.out.println(s.substring(4));
        // System.out.println(s.substring(3,8));
        // System.out.println(s.substring(3,s.length()));

        for(int i=0;i<s.length();i++){
            for(int j=i+1;j<=s.length();j++){
                System.out.print(s.substring(i,j)+" ");
            }
            System.out.println();
        }
    }
}
 