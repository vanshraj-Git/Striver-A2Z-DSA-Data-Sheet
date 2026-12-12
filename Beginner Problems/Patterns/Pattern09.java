//Pattern 9 - Diamond
/*
    * 
   ***
  *****
 *******
*********
*********
 *******
  *****
   ***
    *
 */

import java.util.Scanner;
public class Pattern09{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n = ");
        int n = sc.nextInt();
        for(int i =1;i<=n;i++){
            for(int j=0;j<n-i;j++){
                System.out.print(" ");
            }
            for(int j=0;j<i*2-1;j++){
                System.out.print("*");
            }
        System.out.println("");
        }
        for(int i =1;i<=n;i++){
            for(int j=0;j<i;j++){
                System.out.print(" ");
            }
            for(int j=0;j<n*2-i*2-1;j++){
                System.out.print("*");
            }
        System.out.println("");
        }
        sc.close();
    }
}
