package PATTERN.level2;

import java.util.Scanner;
// A65 B66 C67 D68 E69 F G H  I J K L M N O P Q R S T U V W X Y Z
public class Q100 {
    public static void PrintPattern(int n){
        int PattrenWidth=n;
        int space=0;
        int num=n*(n+1)/2;
        for(int i=1;i<=n;i++){
           
            for(int j=1;j<=space;j++){
               
                System.out.print("   ");
            }
      
          
            for(int j=1;j<=PattrenWidth;j++){
              System.out.print(num-- +"     ");
         
            }
            
            space++;
            PattrenWidth--;
            System.out.println();
        }
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the values of n!  ");
        int n=sc.nextInt();
        PrintPattern(n);
    }
}


// Enter the values of n!  
// 9
// 45     44     43     42     41     40     39     38     37     
//    36     35     34     33     32     31     30     29
//       28     27     26     25     24     23     22
//          21     20     19     18     17     16
//             15     14     13     12     11
//                10     9     8     7
//                   6     5     4
//                      3     2
//                         1