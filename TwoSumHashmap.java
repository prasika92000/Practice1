import java.util.HashMap;
import java.util.Map;

public class TwoSumHashmap {
    public static void main(String[] args) {
  /*   Two Sum Using Hashmap
Input: nums = [2, 7, 11, 15], target = 9
Output:[0, 1] */

int[] nums = {2, 7, 11, 15};
int target = 9;

Map<Integer, Integer> map = new HashMap<>();

for (int i = 0; i < nums.length; i++) {
    int complement = target - nums[i] ;

    if (map.containsKey(complement)) {
        System.out.println( map.get(complement) +  ", " +   i );
        break;
    }
    map.put(nums[i], i);
}
    }
}
