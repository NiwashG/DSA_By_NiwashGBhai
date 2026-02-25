// Test the Rank of a student
// int marks = 72;
// Output: "Distinction" (>=75), "First Class"
// (>=60), "Second Class" (>=50), “Pass“
// (>=35), or “Fail”


import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the marks");
        int n=sc.nextInt();
        String result=n>=75?"Distinction"
                      :n>=60 && n<75?"First Class"
                      :n>=50 && n<60?"Second Class"
                      :n>=35 && n<50?"Pass"
                      :"Fail";
        System.out.println(result);              
    }
}
