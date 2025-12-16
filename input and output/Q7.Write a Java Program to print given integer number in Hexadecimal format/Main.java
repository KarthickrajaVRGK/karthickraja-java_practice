//Q7.Write a Java Program to print given integer number in Hexadecimal format.



import java.util.Scanner;
public class Main{
    public static void main(String[]args){
        Scanner s= new Scanner(System.in);
        int a=s.nextInt();
        System.out.printf("%X",a);
    }
}