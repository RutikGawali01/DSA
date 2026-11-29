import java.util.LinkedHashMap;
import java.util.Map;

public class LC_4094_Count_Frequency_Staircase_Subarrays_I {
    class Solution {
        public boolean isValid(Map<Integer , Integer> map){
            int k = 1;
            for(Map.Entry<Integer , Integer> it : map.entrySet()){
                if(k != it.getValue()){
                    return false;
                }
                k++;
            }
            return true;
        }

        public int countStaircase(int[] nums) {
            int n =  nums.length;
            int  cnt = 0;
            for(int i =  0 ; i< n ; i++){
                Map<Integer , Integer> map = new LinkedHashMap<>();
                map.put(nums[i] , 1);
                for(int  j = i+1  ;  j< n ; j++){
                    map.put(nums[j]  , map.getOrDefault(nums[j] , 0  )+1);
                    if(isValid(map)){
                        cnt++;
                    }

                }
            }

            return n+cnt;

        }
    }
}
