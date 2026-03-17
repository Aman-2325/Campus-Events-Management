import java.io.*;
class Test36{
public static void main(String args[]){
int num[]=new int[5];
Console c=System.console();
for(int i=0;i<5;i++)
num[i]=Integer.parseInt(c.readLine("Enter Number: "));
for(int i=0;i<5;i++)
System.out.println(num[i]*num[i]);
}
}
