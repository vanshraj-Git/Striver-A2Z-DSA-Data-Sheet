//Pattern 8
/*
*********
 *******
  *****
   ***
    *
 */

import java.util.Scanner;
public class Pattern08{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n = ");
        int n = sc.nextInt();
        for(int i =0;i<n;i++){
            for(int j=0; j<i;j++){
                System.out.print(" ");
            }
            for (int j = 1 ;j<=n*2-i*2-1;j++){
                System.out.print("*");
            }
            */for(int j=1; j<i;j++){       //this block is optional
                System.out.print(" ");
            }/*
        System.out.println("");
        }
        sc.close();
    }
}
