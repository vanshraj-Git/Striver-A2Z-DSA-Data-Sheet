//Pattern 16
/*
A
BB
CCC
DDDD
EEEEE
 */

import java.util.Scanner;
public class pattern16{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n = ");
        int n = sc.nextInt();
        for(int i=0;i<n;i++){
            char ch = (char) ('A' + i); //most IMP line here
            for(int j=0;j<=i;j++){
                System.out.print(ch);  
            }
            System.out.println();
        }
        sc.close();
    }
}
