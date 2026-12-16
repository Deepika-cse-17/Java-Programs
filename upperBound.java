//Implement Upper Bound
import java.util.Scanner;
class upperBound {
    int upperBound(int[] arr, int target) {
        // code here
        int low = 0;
        int high = arr.length - 1;
        int ans = arr.length;
        while(low <= high){
            int mid = low + (high - low) /2;
            if(arr[mid] > target){
                ans = mid;
                high = mid - 1;
            }
            else{
                low = mid + 1;
            }
        }
        return ans;
    }
  public static void main(String args[]){
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    int target = sc.nextInt();
    int[] arr= new int[n];
    for(int i = 0; i<n;i++){
      arr[i] = sc.nextInt();
    }
   upperBound up = new upperBound();
   System.out.println(up.upperBound(arr,target));
    sc.close();
}
