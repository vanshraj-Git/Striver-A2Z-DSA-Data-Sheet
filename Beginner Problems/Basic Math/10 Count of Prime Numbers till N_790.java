/*790. Count of Prime Numbers till N
You are given an integer n. You need to find out the number of prime numbers in the range [1, n] (inclusive). Return the number of prime numbers in the range.

A prime number is a number which has no divisors except, 1 and itself.

Example 1:
Input: n = 6

Output: 3

Explanation: Prime numbers in the range [1, 6] are 2, 3, 5.

Example 2:
Input: n = 10

Output: 4

Explanation: Prime numbers in the range [1, 10] are 2, 3, 5, 7.*/

import java.util.Scanner;
public class basic_math {
    public static boolean isPrime(int n){
        int count=0;
        for(int i=1;i<=n;i++){
            if(n%i==0){
                count++;
            }
        }
        if(count==2){
            return true;
        }
        return false;
    }
    public static int prime_till_n(int n){
        int count=0;
        for(int i=1;i<=n;i++){
            if(isPrime(i)){
                count++;
            }
        }
            return count;
    }
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter n :- ");
        int n=sc.nextInt();
        System.out.println(prime_till_n(n));
        sc.close();
    }
}
