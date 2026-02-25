
// WAP to check whether the given
// character is a lower case alphabet or not.

import java.util.Scanner;

// public class Main8 {
//     public static void main(String[] args) {
//         Scanner sc=new Scanner(System.in);
//         System.out.println("Enter any chartor or String  ");
//         char ch=sc.nextLine().charAt(0);
//         String r=ch>='a' && ch<='z'?"lower case alphabet":"Not lower case alphabet";
//         System.out.println(r);
//     }
// }


// public class Main8 {
//     public static void main(String[] args) {
//         Scanner sc=new Scanner(System.in);
//         System.out.println("Enter any chartor or String  ");
//         char ch=sc.next().charAt(0);
//         String r=ch>='a' && ch<='z'?"lower case alphabet":"Not lower case alphabet";
//         System.out.println(r);
//     }
// }

public class Main8 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter any chartor or String  ");
        char ch=sc.next().charAt(0);
        String r=Character.isLowerCase(ch)?"lower case alphabet":"Not lower case alphabet";
        System.out.println(r);
    }
}