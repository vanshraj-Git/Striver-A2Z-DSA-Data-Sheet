/*781. Count all Digits of a Number
You are given an integer n. You need to return the number of digits in the number.
The number will have no leading zeroes, except when the number is 0 itself.

Example 1:
Input: n = 4
Output: 1
Explanation: There is only 1 digit in 4.

Example 2:
Input: n = 14
Output: 2
Explanation: There are 2 digits in 14.

Constraints:
0 <= n <= 5000
n will contain no leading zeroes except when it is 0 itself.
*/
import java.util.Scanner;
public class basic_math {
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter n :- ");
        int n=sc.nextInt();
        int count=0; 
        while(n>0){
            int a=n%10;
            count++;
            n=n/10;
        }
        System.out.print(count);
        sc.close();
    }
}
