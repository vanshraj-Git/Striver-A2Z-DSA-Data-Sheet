/*52. Valid Anagram
Given two strings s and t, return true if t is an anagram of s, and false otherwise.
An Anagram is a word or phrase formed by rearranging the letters of a different word or phrase, typically using all the original letters exactly once.

Example 1:
Input : s = "anagram" , t = "nagaram"
Output : true
Explanation :
We can rearrange the characters of string s to get string t as frequency of all characters from both strings is same.

Example 2:
Input : s = "dog" , t = "cat"
Output : false
Explanation :
We cannot rearrange the characters of string s to get string t as frequency of all characters from both strings is not same.

Constraints:
1 <= s.length , t.length <= 5*104
s and t consist of only lowercase English letters*/

//TC - O(n) and SC - O(k), where k = number of different characters
class Solution {  
    public boolean anagramStrings(String s, String t) {
        if(s.length()!=t.length()) return false; //Basic checks.
        if(s.equals(t)) return true;
        HashMap<Character , Integer> map = new HashMap<>();
        for(int i=0;i<=s.length()-1;i++){   //Counting frequency of each chracter in map.
            if(map.containsKey(s.charAt(i))){
                map.put(s.charAt(i),map.get(s.charAt(i))+1);
            }else{
                map.put(s.charAt(i),1);
            }
        }
        System.out.println(map);
        for(int i=0;i<=s.length()-1;i++){ //Reducing frequency by 1 if already fount 
            if(map.containsKey(t.charAt(i))){
                map.put(t.charAt(i),map.get(t.charAt(i))-1);
            }else{
                return false; 
            } 
        }
        for(int count : map.values()){ //Checking if all values in map are 0 or not
            if(count!=0) return false;
        }
        return true;
    }
}
