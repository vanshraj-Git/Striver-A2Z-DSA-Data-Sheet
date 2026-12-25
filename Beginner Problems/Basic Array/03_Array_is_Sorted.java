/*743. Check if the Array is Sorted I
Return true if the array is sorted in non-decreasing order, and false otherwise. Equal neighbors are allowed: every adjacent pair must satisfy arr[i] <= arr[i + 1].

Example 1:
Input: n = 5, arr = [1,2,3,4,5]

Output: True

Explanation: The given array is sorted i.e Every element in the array is smaller than or equals to its next values, So the answer is True.

Example 2:
Input: n = 5, arr = [5,4,6,7,8]

Output: False

Explanation: The adjacent values 5 and 4 violate non-decreasing order because 5 > 4.

Constraints:
1 ≤ n ≤ 10^6
- 109 ≤ arr[i] ≤ 10^9
*/

  public class basic_array{
    public static void main(String args[]){
        int arr[] = {5,6,3,7,8};  
        System.out.println(isSorted(arr));
    }
    
    public static boolean isSorted(int arr[]){
        for(int i=0;i<arr.length-1;i++){
            if(arr[i]>arr[i+1]){
                return false;
            } 
        }
        return true;
    }
}
