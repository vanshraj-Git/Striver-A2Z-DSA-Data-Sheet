/*Given an array nums of n integers, find the most frequent element in it i.e., the element that occurs the maximum number of times. If there are multiple elements that appear a maximum number of times, find the smallest of them.

Please note that this section might seem a bit difficult without prior knowledge on what hashing is, we will soon try to add basics concepts for your ease! If you know the concepts already please go ahead to give a shot to the problem. Cheers!

Example 1:
Input: nums = [1, 2, 2, 3, 3, 3]

Output: 3

Explanation: The number 3 appears the most (3 times). It is the most frequent element.

Example 2:
Input: nums = [4, 4, 5, 5, 6]

Output: 4

Explanation: Both 4 and 5 appear twice, but 4 is smaller. So, 4 is the most frequent element.

Example 3:
Input: nums = [2, 4, 3, 2, 5, 4]

Output:
2

Constraints:
1 <= n <= 105
1 <= nums[i] <= 104
*/

import java.util.*;
class Solution {
    public int mostFrequentElement(int[] nums) {
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            if(map.containsKey(nums[i])){
                map.put(nums[i],map.get(nums[i])+1);
            }else{
                map.put(nums[i],1);
            }
        }
        int max_count=0;
        int result=0;
        for(int key :map.keySet()){
            int current_count=map.get(key);
            if(current_count>max_count){
                max_count=current_count;
                result=key;
            }else if (current_count == max_count && key < result) {
            result = key;
            }
        }
        return result;
    }
}


