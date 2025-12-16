
//Q6.Write a Java Program to print the given fractional number in 2 digit decimal format.



import java.util.Scanner;
public class Main{
    public static void main(String[]args){
        Scanner s= new Scanner(System.in);
        double a= s.nextDouble();
        System.out.printf("%.2f",a);
    }
}