package Sorting;

import java.util.Arrays;

public class selectionSort {
    public static void main(String[] args){
        sort();
        
    }

    static void sort(){
        int arr[] = {6,2,9,7,1,4};
        int n = arr.length;
        for(int i=0;i<n-1;i++){
            int min = i;
            for(int j = i+1;j<n;j++){
                if(arr[j] < arr[min]){
                    min = j;
                }
            }
            int temp = arr[min];
            arr[min] = arr[i];
            arr[i] = temp;
            
        }
        System.out.println(Arrays.toString(arr));

    }
}
