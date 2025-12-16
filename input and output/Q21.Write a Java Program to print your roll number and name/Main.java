//Q21.Write a Java Program to print your roll number and name in the format: Roll No: 123, Name: John
import java.util.*;
public class Main{
    public static void main(String[]args){
        Scanner s= new Scanner(System.in);
        int a=s.nextInt();
        s.nextLine();
        String b=s.nextLine();
        System.out.println("Roll No: "+a+","+"Name: "+b);
    }
}