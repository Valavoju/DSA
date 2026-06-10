package Searching;

public class firstLastOccurenceOfTarget {

    public static void main(String[] args){
        int nums[] = {5,7,7,8,8,10};
        int target = 8;
        int ans[] = search(nums,target);
        System.out.println("[" +ans[0] + " "+ ans[1]+"]");
        
    }


    static int[] search(int[] nums,int target){
        int ans[] = {-1,-1};
        ans[0] = binarySearchAlgo(nums,target,true);
        ans[1] = binarySearchAlgo(nums,target,false);
        return ans;
    }
    static int binarySearchAlgo(int arr[],int target,boolean firstIndex){
        int ans  = -1;
        int start = 0;
        int end = arr.length -1;

        while(start <= end){
            int mid = start + (end - start) /2;

            if(target < arr[mid]){
                end = mid -1;
            }
            else if(target > arr[mid]){
                start = mid+1;
            }
            else {
                ans = mid;
                if(firstIndex){
                    end = mid -1;
                }else{
                    start = mid +1;
                }
            }
            
        }
        return ans;
    
    }
}
