package Strings;
import java.util.*;
public class roman_to_integer {
    public int romanToInt(String s){

        HashMap<Character,Integer> map = new HashMap<>();
        for(int i = 0; i < s.length(); i++){
            char ch = s.charAt(i);
            if(ch == 'I'){
                map.put(ch,1);
            }
            if(ch == 'V'){
                map.put(ch,5);
            }
            if(ch == 'X'){
                map.put(ch,10);
            }
            if(ch == 'L'){
                map.put(ch,50);
            }
            if(ch == 'C'){
                map.put(ch,100);
            }
            if(ch == 'D'){
                map.put(ch,500);
                
            }if(ch == 'M'){
                map.put(ch,1000);
            }

        }
        

        int ans= 0;
        for(int i = 0; i < s.length(); i++){
            int j = i+1;

            if( j >= s.length()){
                ans+= map.get(s.charAt(i));
                break;
            }
            else if(map.get(s.charAt(i)) >= map.get(s.charAt(j))){
                ans+= map.get(s.charAt(i));
            }
            else{
                ans+= map.get(s.charAt(j)) - map.get(s.charAt(i));
                i++;
            }

        }
        return ans;
    }

    public static void main(String[] args){
        roman_to_integer sol = new roman_to_integer();
        String s = "MCMXCIV";
        int result = sol.romanToInt(s);
        System.out.println(result);

    }
}


