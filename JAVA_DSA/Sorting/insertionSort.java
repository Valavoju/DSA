package Sorting;
import java.util.Arrays;

public class insertionSort {
    public static void main(String[] args){
        sort();
    }

    static void sort(){
        int arr[] = {5,4,3,2,1};
        int n = arr.length;

        for(int i=1 ;i< n;i++){
            int key = arr[i];
            for(int j = i-1;j>=0;j--){
                if(arr[j] > key){
                    arr[j+1] = arr[j];
                    arr[j] = key;
                }
            }
        }
        System.out.println(Arrays.toString(arr));
    }
}
