package Sorting;

public class isSorted {
    public static void main(String[] args){
        
        checksorted();
    }
    static void checksorted(){
        int arr[] = {1,1,2,3,4,5,6};
        int n = arr.length;
        for(int i = 1; i < n; i++){
            if(arr[i] >= arr[i-1]){
                continue;
            }
            else{
                System.out.println("Array is not sorted ");
                break;
            }
        }
        System.out.println("Array is sorted");
    }
}
