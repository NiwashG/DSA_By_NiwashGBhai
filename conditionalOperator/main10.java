// Given a character, check if it's uppercase,
// lowercase, digit or special character.

import java.util.Scanner;

// public class main10 {
//     public static void main(String[] args) {
//         Scanner sc =new Scanner(System.in);
//         System.out.println("Given a character, check if it's uppercase   lowercase, digit or special character.");
//         char ch=sc.next().charAt(0);
//         String s=Character.isUpperCase(ch)?"it's uppercase"
//                  :Character.isLowerCase(ch)?"lowercase"
//                  :Character.isDigit(ch)?"Digit"
//                  :"special character";
//         System.out.println(s);         
//     }
// }



public class main10 {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("Given a character, check if it's uppercase   lowercase, digit or special character.");
        char ch=sc.next().charAt(0);
        String s=ch>='A' && ch<='Z'?"it's uppercase"
                 :ch>='a' && ch<='z'?"lowercase"
                 :ch>='0' && ch<='9'?"Digit"
                 :"special character";
        System.out.println(s);         
    }
}
