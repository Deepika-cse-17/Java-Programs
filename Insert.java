// Sorted Array Insert Position
import java.util.Scanner;
class Solution {
    public int searchInsertK(int arr[], int k) {
        // code here
        int low  = 0;
        int high = arr.length -1;
        while (low<=high){
            int mid = low + (high - low) / 2;
            if( arr[mid] == k){
                return mid;
            }
            else if( arr[mid] < k){
                low = mid +1;
            }
            else if(arr[mid] >  k){
                high = mid - 1;
            }
            
        }
        
        return low;
    }
  public static void main(String args[]){
    Scanner sc = new Scanner(System.in);
    int k = sc.nextInt();
    int n = sc.nextInt();
    int[] arr= new int[];
    for(int i = 0; i< n; i++){
      arr[i]=sc.nextInt();
    }
    System.out.print(searchInsertK(arr,k));
    sc.close();
};
