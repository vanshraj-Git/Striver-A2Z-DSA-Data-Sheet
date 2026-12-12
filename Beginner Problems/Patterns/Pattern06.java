//Pattern 6
/*
12345
1245
123
12
1
 */

import java.util.Scanner;
public class Pattern06{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n = ");
        int n = sc.nextInt();
        for(int i = n ; i>=1 ; i--){
            System.out.println();
            for(int j =1;j<=i;j++){
                System.out.print(j);
            }
        }
        sc.close();
    }    
}
