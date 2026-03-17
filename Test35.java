import java.io.*;
class Test35{
public static void main(String args[]){
Console c=System.console();
int l=Integer.parseInt(c.readLine("Enter value of L: "));
int b=Integer.parseInt(c.readLine("Enter value of B: "));
System.out.println("Area is: "+(l*b));
}
}
