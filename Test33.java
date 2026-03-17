import java.io.*;
class Test33{
public static void main(String args[]){
Console c=System.console();
String s=c.readLine("Enter a number: ");
int num=Integer.parseInt(s);
//int sq=num+num;
System.out.println(num+num);
}
}
