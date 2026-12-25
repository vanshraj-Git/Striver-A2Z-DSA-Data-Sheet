/*693. GCD of Two Numbers
You are given two integers n1 and n2. You need find the Greatest Common Divisor (GCD) of the two given numbers. Return the GCD of the two numbers.

The Greatest Common Divisor (GCD) of two integers is the largest positive integer that divides both of the integers.

Example 1:
Input: n1 = 4, n2 = 6

Output: 2

Explanation: Divisors of n1 = 1, 2, 4, Divisors of n2 = 1, 2, 3, 6

Greatest Common divisor = 2.

Example 2:
Input: n1 = 9, n2 = 8

Output: 1

Explanation: Divisors of n1 = 1, 3, 9 Divisors of n2 = 1, 2, 4, 8.

Greatest Common divisor = 1.

Constraints:
1 <= n1, n2 <= 1000*/

//First approach (without making array just check both number at same time)

Euclidean Algorithm (Optimal Solution)
class Solution {
    public int GCD(int n1, int n2) {
        // Convert both numbers to non-negative values first. 
        int a = Math.abs(n1);
        int b = Math.abs(n2);
        if (a == 0 && b == 0) {
            return 0;
        }
        while (b != 0) {
            int temp = b;
            b = a % b; 
            a = temp;
        }
        return a;
    }
}


OR (brute force)
  class Solution {
    public int GCD(int n1, int n2) {
        int gcd=1;
        if(n2>n1){
            for(int i=1;i<=n2;i++){
                if(n2%i==0 && n1%i==0){
                    gcd=i;
                }
            }
        }else if(n1>n2){
             for(int i=1;i<=n1;i++){
                if(n2%i==0 && n1%i==0){
                    gcd=i;
                }
            }
        }else{
            gcd=n1;
        }
        return gcd;
    }
}

