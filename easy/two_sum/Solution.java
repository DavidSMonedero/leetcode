package easy.two_sum;

import java.util.HashMap;
import java.util.Map;

public class Solution {

    public static int[] sumOfNums(int[] nums, int target){
        Map<Integer,Integer> nums_map = new HashMap<>();
        for(int i = 0; i < nums.length; i++){
            int current_num = nums[i];
            int search_num = target - current_num;
            boolean contains = nums_map.containsKey(search_num);
            if(contains) return new int[]{i,nums_map.get(search_num)};
            nums_map.put(current_num,i);

        }
        return null;
    }
}
