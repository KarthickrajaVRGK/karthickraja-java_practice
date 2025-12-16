//Q8.Write a Java Program to print given integer number in Octal format.



import java.util.Scanner;
public class Main{
    public static void main(String[]args){
        Scanner s= new Scanner(System.in);
        int a=s.nextInt();
        System.out.printf("%o",a);
    }
}