import java.io.*;
class Test46{
int n1;int n2;
Test46(){
n1=10;
n2=20;
}
void input(){
Console c=System.console();
n1=Integer.parseInt(c.readLine("Enter value for N1:"));
n2=Integer.parseInt(c.readLine("Enter value for N2:"));
}
void show(){
System.out.println("n1="+n1+"\t n2="+n2+"\t Sum="+(n1+n2));
}
public static void main(String args[]){
Test46 t1=new Test46();
t1.show();
t1.input();
t1.show();
System.out.println("Exit from main");
}
}