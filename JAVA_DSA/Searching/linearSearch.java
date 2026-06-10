package Searching;

public class linearSearch {
    public static void main(String[] args){
        int arr[] = {2,4,5,7,81,9};
        int target = 81;
        int n = arr.length;

        for(int i = 0 ;i < n; i++){
            if(arr[i] == target){
                System.out.println("Element found at index:" + i);
                return;
            }
        }
        System.out.println("Element not found");
    }
}
