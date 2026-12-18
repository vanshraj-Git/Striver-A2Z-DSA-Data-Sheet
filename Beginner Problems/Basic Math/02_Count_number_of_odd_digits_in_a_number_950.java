/*
950. Count number of odd digits in a number

You are given an integer n. You need to return the number of odd digits present in the number.
The number will have no leading zeroes, except when the number is 0 itself.

Example 1:
Input: n = 5
Output: 1
Explanation: 5 is an odd digit.

Example 2:
Input: n = 25
Output: 1
Explanation: The only odd digit in 25 is 5.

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
            if(a%2==1){
            count++;
            }
            n=n/10;
        }
        System.out.print(count);
        sc.close();
    }
}
