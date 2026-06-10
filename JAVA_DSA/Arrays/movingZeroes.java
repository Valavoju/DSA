
import java.util.*;

public class movingZeroes {
    public static void main(String[] args){
        moveZeroes();
    }

    static void moveZeroes(){
        int arr[] = {0,1,0,3,12};
        int n = arr.length;
        int left =0;

        for(int right = 0 ; right < n ; right++){
            if(arr[right] !=0){
                int temp = arr[left];
                arr[left] = arr[right];
                arr[right] = temp;
                left++;
            }
        }
        System.out.println(Arrays.toString(arr));
    }
}
