// WAP to check whether the given
// character is an alphabet or not.

import java.util.Scanner;

// public class Main9 {
//     public static void main(String[] args) {
//         Scanner sc=new Scanner(System.in);
//         System.out.println("Enter any charactor for checking alphbet");
//         char ch=sc.nextLine().charAt(0);
//         String r=(ch>='A'&& ch<='Z') || (ch>='a'&& ch<='z')?"an alphabet":"Not an alphabet";
//         System.out.println(r);
//     }
// }


// public class Main9 {
//     public static void main(String[] args) {
//         Scanner sc=new Scanner(System.in);
//         System.out.println("Enter any charactor for checking alphbet");
//         char ch=sc.next().charAt(0);
//         String r=(ch>='A'&& ch<='Z') || (ch>='a'&& ch<='z')?"an alphabet":"Not an alphabet";
//         System.out.println(r);
//     }
// }




public class Main9 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter any charactor for checking alphbet");
        char ch=sc.nextLine().charAt(0);
        String r=Character.isAlphabetic(ch)?"an alphabet":"Not an alphabet";
        System.out.println(r);
    }
}