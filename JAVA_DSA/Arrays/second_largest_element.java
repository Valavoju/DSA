
import java.util.*;

public class second_largest_element {
    public static void main(String[] args){
        secondLargest();
    }

    static void secondLargest(){
        int arr[] = {3,4,5,1,2,6,6,7,7};
        int n = arr.length;

        int largest = arr[0];
        int secondlargest= Integer.MIN_VALUE;
        for(int i =0; i < n; i++){
            if(arr[i] > largest){
                largest = arr[i];
            }
        }
        for(int j =0; j < n; j++){
            if(arr[j] > secondlargest && arr[j] < largest){
                secondlargest = arr[j];
            }
        }
        int diff = largest - secondlargest;
        System.out.println(diff);
        

    }
}