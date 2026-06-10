import java.util.*;
public class countPairs {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>(Arrays.asList(-1, 1, 2, 3, 1));

        countPairs obj = new countPairs();

        int target = 2;

        int ans = obj.CtPairs(list, target);

         System.out.println(" Count : " + ans);

    }

    public int CtPairs(List<Integer> nums, int target) {
        Collections.sort(nums);

        int i = 0;
        int j = nums.size() - 1;
        int count  = 0;

        while( i < j) {
            int sum = nums.get(i) + nums.get(j);

            if(sum < target) {
                count  = count  +(j -i);
                i = i + 1;
            }
            else {
                j = j - 1;
            }

        }
        return count;
    }
}
