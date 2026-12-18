import java.util.Scanner;
class CountOccurence {
    int countFreq(int[] arr, int target) {
        // code here
        int first = -1;
        int last = -1;
        int low = 0 , high = arr.length - 1;
        while(low <= high){
            int mid = low + (high - low) / 2;
            if(arr[mid] == target){
                first = mid;
                high = mid - 1;
            }
            else if (arr[mid] < target){
                low = mid + 1;
            }
            else{
                high = mid - 1;
            }
        }
        if(first == - 1) return 0;
        low = 0;
        high = arr.length - 1;
        while(low <= high){
            int mid = low +(high - low) /2;
            if(arr[mid] == target){
                last = mid ;
                low = mid + 1;
            }
            else if( arr[mid] < target){
                low = mid + 1;
            }
            else{
                high = mid - 1;
            }
        }
        return last - first + 1;
    }
  public static void main(String args[]){
    Scanner sc = new Scanner(System.in);
    int target = sc.nextInt();
    int n = sc.nextInt();
    int[] arr= new int[n];
    for(int i = 0; i<n;i++){
      arr[i]=sc.nextInt();
    }
    CountOccurence s1 = new CountOccurence();
    System.out.print(s1.countFreq(arr,target));
    sc.close();
  }
    
}
