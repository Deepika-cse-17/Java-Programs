import java.util.Scanner;
class Solution {
  static  void printGfg(int n) {
        // code here
        for(int i = 0 ; i<n ; i++){
            System.out.print("GFG ");
        }
    }
  public static void main(String args[]){
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    printGfg(n);
    sc.close();
  }
}
