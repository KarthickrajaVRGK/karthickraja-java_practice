//Q11.Write a Java Program to print the ASCII value of a character.


import java.util.Scanner;
public class Main{
    public static void main(String[]args){
        Scanner s= new Scanner(System.in);
        char a= s.next().charAt(0);
        System.out.println((int)a);
    }
}