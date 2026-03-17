import java.io.*;
class Test34{
public static void main(String args[]){
Console c=System.console();
int num=Integer.parseInt(c.readLine("Enter a number: "));
System.out.println(num*num*num);
}
}
