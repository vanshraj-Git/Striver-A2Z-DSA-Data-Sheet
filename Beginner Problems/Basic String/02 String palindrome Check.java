/*895. Palindrome Check
You are given a string s. Return true if the string is palindrome, otherwise false.
A string is called palindrome if it reads the same forward and backward.

Example 1:
Input : s = "hannah"
Output : true
Explanation :
The given string when read backward is -> "hannah", which is same as when read forward.
Hence answer is true.

Example 2:
Input : s = "aabbaaa"
Output : false
Explanation :
The given string when read backward is -> "aaabbaa", which is not same as when read forward.
Hence answer is false.

Constraints:
1 <= s.length <= 105
s consist of only uppercase and lowercase English characters.*/

//TC-O(n) and SC-O(n)
class Solution {   
    public boolean palindromeCheck(String s) {
        char arr[]=s.toCharArray(); //String turned into array
        for(int i=0;i<arr.length/2;i++){//Reversed the array or one can say reverse string
            int j = arr.length-1-i;
            char temp1= arr[i];
            arr[i]=arr[j];
            arr[j]=temp1;   
        }
        String reversed = new String(arr); //Array to string
        if(s.equals(reversed)){
            return true;
        }
        return false;
    }
}
