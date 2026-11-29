//check the same string
import java.util.Scanner;
class SameString{
  public static boolean areStringSame(String s1, String s2){
    return s1.equals(s2);
  }
  public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter first string: ");
    String s1 = sc.nextLine();
    System.out.print("Enter second string: ");
    String s2 = sc.nextLine();
    System.out.println("Are Strings same?" + areStringSame(s1,s2));
    sc.close();
}
