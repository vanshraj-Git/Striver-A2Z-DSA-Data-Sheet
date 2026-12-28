/*
749. Sum of Highest and Lowest Frequency
Given an array of n integers, find the sum of the frequencies of the highest occurring number and lowest occurring number.
Example 1:
Input: arr = [1, 2, 2, 3, 3, 3]
Output: 4
Explanation: The highest frequency is 3 (element 3), and the lowest frequency is 1 (element 1). Their sum is 3 + 1 = 4.
Example 2:
Input: arr = [4, 4, 5, 5, 6]
Output: 3
Explanation: The highest frequency is 2 (elements 4 and 5), and the lowest frequency is 1 (element 6). Their sum is 2 + 1 = 3.
Example 3:
Input: arr = [10, 9, 7, 7, 8, 8, 8]
Output:
4
Constraints:
1 <= n <= 105
1 <= arr[i] <= 104
*/


import java.util.*;
public class basic_hash{
public static void main(String args[]){
int nums[]={1,2,2,3,3,3};
HashMap<Integer,Integer> map= values_in_hash(nums);
int max=max_freq(map);
int min=min_freq(map,nums);
System.out.println(max+min);
}
public static HashMap<Integer,Integer> values_in_hash(int nums[]){ //Key value pairs crated and stored in Hashmap.
    HashMap<Integer,Integer> map= new HashMap<>();
      for(int i=0;i<nums.length;i++){ 
        if(map.containsKey(nums[i])){
            map.put(nums[i],map.get(nums[i])+1);
        }else{
            map.put(nums[i],1);
        }
      }
      return map;
}
public static int max_freq(HashMap<Integer, Integer> map){ //max frequency
    int max_key=0;
    int result=0;
    int current_key=0;
    for(int key:map.keySet()){
        current_key=map.get(key);
        if(current_key>=max_key){
            max_key=current_key;
            result=key; //Maximum frequency key is stored
        }
    }
    return max_key; 
    }
public static int min_freq(HashMap<Integer, Integer> map , int nums[]){
    int min_key=nums[0];
    int result=0;
    int current_key=0;
    for(int key:map.keySet()){
        current_key=map.get(key);
        if(current_key<=min_key){
            min_key=current_key;
            result=key; //Maximum frequency key is stored
        }
    }
    return min_key; 
    }
}

so is my code good enough to pass all test cases
