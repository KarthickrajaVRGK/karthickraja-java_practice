//Q17.Write a Java Program to print a character in double quotes.

import java.util.*;
public class Main{
    public static void main(String[]args){
        Scanner s=new Scanner(System.in);
        char a=s.next().charAt(0);
        System.out.println("\""+a+"\"");
    }
}