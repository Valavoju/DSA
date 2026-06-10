package Strings;

public class AddStrings {
    public String addStrings(String num1, String num2){
        int s1 = Integer.parseInt(num1);
        int s2 = Integer.parseInt(num2);

        int S = s1+ s2;

        return Integer.toString(S);
    }
    public static void main(String[] args){
        AddStrings sol = new AddStrings();
        String num1 = "11";
        String num2 = "123";
        System.out.println(sol.addStrings(num1,num2));

    }
}
