/*357. Reverse a String II
Given a string, the task is to reverse it. The string is represented by an array of characters s.

Perform the reversal in place with O(1) extra memory.

Note: no need to return anything, modify the given list.

Example 1:
Input : s = ["h", "e" ,"l" ,"l" ,"o"]

Output : ["o", "l", "l", "e", "h"]

Explanation :

The given string is s = "hello" and after reversing it becomes s = "olleh".

Example 2:
Input : s = ["b", "y" ,"e" ]

Output : ["e", "y", "b"]

Explanation :

The given string is s = "bye" and after reversing it becomes s = "eyb".

Example 3:
Input : s = ["h", "a" ,"n" ,"n" ,"a", "h"]

Output:
["h", "a" ,"n" ,"n" ,"a", "h"]

Constraints:
1 <= s.length <= 105
s consist of only lowercase and uppercase English characters.*/


class Solution {
    public void reverseString(List<Character> s) { 
    for(int i=0;i<s.size()/2;i++){ 
        int j=s.size()-1-i; //Last Element
        char temp=s.get(i); //First element
        s.set(i,s.get(j)); //First element = last element
        s.set(j,temp); //Last element = first element
    }
    }
}














