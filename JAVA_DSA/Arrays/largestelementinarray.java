
public class largestelementinarray {
    public static void main(){
        int n=5;
        int arr[] = {1,6,2,3,5};
        int largest = arr[0];
        for(int i=1; i<n; i++){
            if(arr[i] > largest){
                largest = arr[i];
            }
        }
        System.out.println("Largest element in the array is: " + largest);
    }       
}
