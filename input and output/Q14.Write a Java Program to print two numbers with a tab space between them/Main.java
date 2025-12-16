//Q14.Write a Java Program to print two numbers with a tab space between them.

import java.util.*;
public class Main{
    public static void main(String[]args){
        Scanner s=new Scanner(System.in);
        int a=s.nextInt();
        int b=s.nextInt();
        System.out.println(a+"\t"+b);
    }
}