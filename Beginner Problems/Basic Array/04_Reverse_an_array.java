/*741. Reverse an array
Reverse the elements of the given array in place. Modify the original array using O(1) extra space.

Example 1:
Input: n=5, arr = [1,2,3,4,5]

Output: [5,4,3,2,1]

Explanation: The reverse of the array [1,2,3,4,5] is [5,4,3,2,1]

Example 2:
Input: n=6, arr = [1,2,1,1,5,1]

Output: [1,5,1,1,2,1]

Explanation: The reverse of the array [1,2,1,1,5,1] is [1,5,1,1,2,1].

Constraints:
1 <= n <= 104

1 <= arr[i] <= 105
*/

class Solution {
    public void reverse(int[] arr, int n) {
        int min=0;
        int max=n-1;
        int temp=0;
        while(min<max){
            temp=arr[max];
            arr[max]=arr[min];
            arr[min]=temp;
            min++;
            max--;
        }
    }
}
