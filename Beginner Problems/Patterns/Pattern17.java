//Pattern 17
/*
    A
   ABA
  ABCBA
 ABCDCBA
ABCDEDCBA
 */

import java.util.Scanner;
public class pattern17{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n = ");
        int n = sc.nextInt();
        for(int i=1;i<=n;i++){
            char ch1 = (char) ('A'+i-2);
            for(int j=0;j<n-i;j++){
                System.out.print(" ");  
            }
            for(char ch ='A';ch<='A'+i-1;ch++){
                System.out.print(ch);  
            }
            for(char ch=ch1;ch>='A';ch--){
                System.out.print(ch); 
            }
            System.out.println();
        }
        sc.close();
    }
}
