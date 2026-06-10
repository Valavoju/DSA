package Strings;

public class sumofallsubstrings {
    public static int addSubString(String s){

        int sum=0;

        for(int i=0 ; i<s.length();i++){
            for (int j=i+1;j<=s.length();j++){
                String sub = s.substring(i,j);
                System.out.print(sub+" ");
                sum += Integer.parseInt(sub);
            }
        }
        System.out.println();
        return sum;
    }

    public static void main(String[] args){
        String s="123";
        System.out.println(addSubString(s));
    }
}
