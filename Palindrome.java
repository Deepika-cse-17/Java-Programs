// palindrome Integer
class main{
public boolean isPalindrome(int n){
   n=Math.abs(n);
   int original = n;
   int reversed = 0;
   while(n!=0){
     int digit = n%10;
     reversed = reversed * 10 + digit;
     n=n/10;
  }
   return original == reversed ;
  }
}
