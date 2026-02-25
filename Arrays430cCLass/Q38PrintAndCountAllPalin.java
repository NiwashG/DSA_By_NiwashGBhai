package Arrays430cCLass;

public class Q38PrintAndCountAllPalin {

    public static boolean isPalindrome(int n){
        int num=n;
        int rev=0;
        while (n>0) {
           int lastDigit=n%10;
           rev=rev*10+lastDigit;
           n=n/10; 
        }
        return num==rev;

    }
    public static void isPalindromeOrNot(int ar[]){
       int count=0;

        for(int i:ar){
            if(isPalindrome(i)){
                System.out.println("Palindrome Number is : "+i);
                count++;
            }
        }
       System.out.println("Total number of Palindromic Number is : "+count);
    }
    public static void main(String[] args) {
        int a[]={1,2,3,4,5,6,7,8,9,6,11,13,14,121,1331};
        isPalindromeOrNot(a);
      
    }
}
