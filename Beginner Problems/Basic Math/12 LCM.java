/*792. LCM of two numbers
You are given two integers n1 and n2. You need find the Lowest Common Multiple (LCM) of the two given numbers. Return the LCM of the two numbers.

The Lowest Common Multiple (LCM) of two integers is the lowest positive integer that is divisible by both the integers.

Example 1:
Input: n1 = 4, n2 = 6

Output: 12

Explanation: 4 * 3 = 12, 6 * 2 = 12.

12 is the lowest integer that is divisible both 4 and 6.

Example 2:
Input: n1 = 3, n2 = 5

Output: 15

Explanation: 3 * 5 = 15, 5 * 3 = 15.

15 is the lowest integer that is divisible both 3 and 5.

Example 3:
Input: n1 = 4, n2 = 12

Output:
12

Constraints:
1 <= n1, n2 <= 1000 
*/

//Brute force (my approach)
class Solution {
    public int LCM(int n1, int n2) {
        int lcm=0;
        int max=Math.max(n1,n2);
        int min=Math.min(n1,n2);
        for(int i=1;i<=max;i++){
            if((min*i)%max==0){
                lcm=min*i;
                break;
            }
        }
        return lcm;
    }
}
