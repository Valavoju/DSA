

import java.util.*;

public class rotateArrayByDPos {
    public static void main(String[] args){
        rotate();
    }

    static void rotate(){
        int arr[] = {1,2,3,4,5,6,7};
        int n = arr.length;
        int d =3;

        int temp[] = new int[d];
        for(int i=0; i<d;i++){
            temp[i] = arr[i];
        }
        for(int i = d; i< n ;i++){
            arr[i-d] = arr[i];
        }
        for(int i = 0; i < d ;i++){
            arr[n-d +i] = temp[i];
        }
        System.out.println(Arrays.toString(arr));
    }
}
