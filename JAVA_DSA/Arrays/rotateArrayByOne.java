
import java.util.Arrays;

public class rotateArrayByOne {
    public static void main(String[] args){
        rotate();
    }

    static void rotate(){
        int arr[] = {1,2,3,4,5};
        int n = arr.length;
        int temp = arr[0];

        for(int i = 0; i < n-1; i++){
            arr[i] = arr[i+1];
            arr[i+1] = temp;
        }


        System.out.println(Arrays.toString(arr));
    }
}
