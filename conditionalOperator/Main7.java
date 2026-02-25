


// WAP to check whether the given
// character is an upper case alphabet or
// not.
import java.util.Scanner;

public class Main7 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the String or any thing   ");
        char ch=sc.nextLine().charAt(0);
        String r=ch>='A' && ch<='Z'?"upper case alphabet":"Not upper case alphabet";
        System.out.println(r);
    }
}
