
import java.util.*;

public class unionArray {
    public static void main(String[] args){
        union();
    }

    static void union(){
        int arr1[]={1,2,3,4,5};
        int arr2[]={2,2,4,6,7};
        int n1 = arr1.length;
        int n2 = arr2.length;

        Set<Integer> st = new HashSet<>();

        for(int i = 0; i < n1; i++){
            st.add(arr1[i]);
        }

        for(int j = 0; j < n2; j++){
            st.add(arr2[j]);

        }

        int un[] = new int[st.size()];
        
        for(int i = 0; i < st.size(); i++){
            un[i] = (int)st.toArray()[i];

        }
        System.out.println(Arrays.toString(un));

    }
}
