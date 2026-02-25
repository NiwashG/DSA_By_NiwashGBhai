// Given three numbers, print them in
// sorted order (ascending)

// int a = 9, b = 2, c = 7;

// Output: 2 7 9

import java.util.Scanner;

public class Main18 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the 1st number");
        int a=sc.nextInt();
        System.out.println("Enter the 2nd number");
        int b=sc.nextInt();
        System.out.println("Enter the 3rd number");
        int c=sc.nextInt();

        int max=(a>b && a>c)?a
                :(b>a && b>c) ?b
                :c  ;
        int min=(a<b && a<c)?a
                :(b<a && b<c) ?b
                :c  ;
        int mid =(a>b && a>c)?(b>c?b:c)
                :(b>a && b>c)?(a>c?a:c)
                :a>b?a:b;
                System.out.println(min+" "+mid+" "+max);


      

               
    }
}
