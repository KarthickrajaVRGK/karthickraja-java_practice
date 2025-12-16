//Q19.Write a Java Program to print an integer with a plus sign (+) before it.

import java.util.Scanner;
public class Main{
    public static void main(String[]args){
        Scanner s=new Scanner(System.in);
        int a=s.nextInt();
        System.out.println("+"+a);
    }
}