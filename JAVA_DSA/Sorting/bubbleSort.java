package Sorting;
import java.util.*;

public class bubbleSort {
    public static void main(String[] args){
        sort();
    }

    static void sort(){
        int arr[] = {3,6,1,9,2,7,4};
        int n = arr.length;

        for(int i=n-1; i>=1;i--){
            for(int j=0;j<=i-1;j++){
                if(arr[j] < arr[j+1]){
                    int temp = arr[j+1];
                    arr[j+1] = arr[j];
                    arr[j] = temp;
                }
            }
        }
        System.out.println(Arrays.toString(arr));
    }
}


