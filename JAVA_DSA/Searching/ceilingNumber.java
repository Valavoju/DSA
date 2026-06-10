package Searching;

public class ceilingNumber {

    public static void main(String[] args){
        int arr[] = {2,4,6,11,12,14,20,36,48};
        int target = 49;
        int ans = ceilingnum(arr,target);
        System.out.println(ans);
        

    }

    static int ceilingnum(int arr[],int target){
        int start = 0;
        int end = arr.length -1;

        if(target > arr[end]){
            return -1;
        }

        while(start <= end){
            int mid = start + (end - start) /2;

            if(target < arr[mid]){
                end = mid -1;
            }
            else if(target > arr[mid]){
                start = mid+1;
            }
            else if(target == arr[mid]){
                return mid;
            }
        }
        
        return start;
    }
}


