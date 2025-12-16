//Q22.Write a Java Program to print your marks in 5 subjects each on a new line.

import java.util.*;
public class Main{
    public static void main(String[]args){
        Scanner s= new Scanner(System.in);
        int a=s.nextInt();
        int b=s.nextInt();
        int c=s.nextInt();
        int d=s.nextInt();
        int e=s.nextInt();
        
        System.out.println("SUB1: "+a+","+"SUB2: "+b+"SUB3: "+c+","+"SUB4: "+d+","+"SUB5:"+e);
    }
}