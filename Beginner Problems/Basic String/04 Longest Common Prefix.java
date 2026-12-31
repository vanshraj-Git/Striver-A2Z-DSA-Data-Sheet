/*79. Longest Common Prefix
Write a function to find the longest common prefix string amongst an array of strings.
If there is no common prefix, return an empty string "".

Example 1:
Input : str = ["flowers" , "flow" , "fly", "flight" ]
Output : "fl"

Explanation :
All strings given in array contains common prefix "fl".

Example 2:
Input : str = ["dog" , "cat" , "animal", "monkey" ]
Output : ""

Explanation :
There is no common prefix among the given strings in array.

Constraints:
1 <= str.length <= 200
1 <= str[i].length <= 200
str[i] contains only lowercase English letters.
*/

import java.util.*;
class Solution {    
    public String longestCommonPrefix(String[] str) {
        int length = str.length-1;  //array length
        if(str.length==0){
            return "";
        }
        int i=0;
        String common = str[0]; 
        while(i<length){
            int count=0;
            String next_comparison= str[i+1];
            for(int j=0;j<Math.min(common.length(),next_comparison.length());j++){ // Trimming common String after each comparison 
                if(common.charAt(j) == next_comparison.charAt(j)){//Setting end variable untill common
                    count++;   
                }else{
                    break; //Breaking the loop once it is not equal 
                }
            }
            common=common.substring(0,count);  
            i++;
        }
        return common;
    }
}
