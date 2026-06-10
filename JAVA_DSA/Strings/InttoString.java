package Strings;

import java.util.*;

public class InttoString {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        // String s = Integer.toString(n);// 1st Menthod
        String s="";
        s+=n;
        System.out.println(s);

    }
}
