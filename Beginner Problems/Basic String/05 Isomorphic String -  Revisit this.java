/*252. Isomorphic Strings
Given two strings s and t, determine if they are isomorphic. Two strings s and t are isomorphic if the characters in s can be replaced to get t.
All occurrences of a character must be replaced with another character while preserving the order of characters. No two characters may map to the same character, but a character may map to itself.

Example 1:
Input : s = "egg" , t = "add"
Output : true
Explanation :
The 'e' in string s can be replaced with 'a' of string t.
The 'g' in string s can be replaced with 'd' of t.
Hence all characters in s can be replaced to get t.

Example 2:
Input : s = "apple" , t = "bbnbm"
Output : false
Explanation :
Strings are matched index by index.
At index 0, 'a' maps to 'b'.
At index 1, 'p' also maps to 'b'.
This is invalid because two different characters (a and p) cannot map to the same character (b) in a one-to-one mapping.
Therefore, no valid mapping exists and the output is false.

Example 3:
Input : s = "paper" , t = "title"
Output:
true

1 <= s.length <= 103
s.length == t.length
s and t consist of only lowercase English letters.*/


//TC: O(n * k)  n = length of string, k = different characters
//SC: O(k)      map stores at most k pairs
class Solution {
    public boolean isomorphicString(String s, String t) {
        if(s.length()!=t.length()){ //Basic check
            return false;
        }
        HashMap <Character , Character> map = new HashMap<>();
        for(int i=0;i<s.length();i++){ //Looping
            char s_char=s.charAt(i);
            char t_char=t.charAt(i);

            if(map.containsKey(s_char)){  //Checks if it contains curent key in map
                if(map.get(s_char)!=t_char){ //Checks if value stored equals current value
                return false;
                }
            }else{
                if (map.containsValue(t_char)){ //Checks if value is repeated
                 return false;   
                }else{
                    map.put(s.charAt(i),t.charAt(i)); //new pair
                }  
            }   
        }
        return true; // no conflicts found
    }
}
    
