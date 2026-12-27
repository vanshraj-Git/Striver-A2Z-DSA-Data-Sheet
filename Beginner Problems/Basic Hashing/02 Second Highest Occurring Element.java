/*742. Second Highest Occurring Element
Given an array of n integers, find the second most frequent element in it.

If there are multiple elements that appear second most frequent times, find the smallest of them.

If second most frequent element does not exist return -1.

Example 1:
Input: arr = [1, 2, 2, 3, 3, 3]

Output: 2

Explanation:

The number 2 appears the second most (2 times) and number 3 appears the most(3 times). 

Example 2:
Input: arr = [4, 4, 5, 5, 6, 7]

Output: 6

Explanation:

Both 6 and 7 appear second most times, but 6 is smaller.

Example 3:
Input: arr = [10, 9 ,7, 7]

Output:
9*/
import java.util.*;
class Solution {
    public int secondMostFrequentElement(int[] nums) {
     HashMap<Integer,Integer> map=new HashMap<>();
     for(int i=0;i<nums.length;i++){
        if(map.containsKey(nums[i])){
            map.put(nums[i],map.get(nums[i])+1);
        }else{
            map.put(nums[i],1);
        }
     }
     int max_count=0;
     int min_count=0;
        int result=0;
        int highest_freq_key=0;
        int second_freq_key=-1;
        for(int key :map.keySet()){
            int current_count=map.get(key);
            if(current_count>max_count){
                min_count=max_count;
                max_count=current_count;
                second_freq_key=highest_freq_key;
                highest_freq_key=key;
            }else if(current_count==max_count){
                highest_freq_key = Math.min(highest_freq_key, key);
            }else if(current_count>min_count && current_count<max_count){
                min_count=current_count;
                second_freq_key=key;
            }
            else if(current_count==min_count && key<second_freq_key){
                second_freq_key=key;
            }
            }
        if (min_count == 0) {
        return -1;
        }
    return second_freq_key;
    }
}
