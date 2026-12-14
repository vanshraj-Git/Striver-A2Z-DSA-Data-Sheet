//Pattern 14
/*
E 
D E 
C D E 
B C D E 
A B C D E
 */

import java.util.Scanner;
public class pattern18{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n = ");
        int n = sc.nextInt();
        for(int i=0;i<n;i++){
            char ch1 = (char) ('A'+n-1);
            for(char ch=(char) (ch1 - i);ch<=ch1;ch++){
                System.out.print(ch); 
            }
            System.out.println();
        }
        sc.close();
    }
}
