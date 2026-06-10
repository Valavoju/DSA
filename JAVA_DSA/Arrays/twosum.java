
import java.util.*;

public class twosum {
    public int [] twoSum(int[] nums,int target){
        HashMap<Integer,Integer> map = new HashMap<>();
        int n = nums.length;
        for(int i = 0 ; i < n ; i++){
            int compliment = target - nums[i];
            if(map.containsKey(compliment)){
                return new int[]{map.get(compliment),i};
            }
            map.put(nums[i],i);
        }
        return new int[]{};
    }
    public static void main(String[] args){
        twosum sol = new twosum();
        int[] nums = {2,7,11,15};
        int target = 9;
        int[] result = sol.twoSum(nums,target);
        System.out.println(Arrays.toString(result));
    }
}
