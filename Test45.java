import java.io.*;
class Test45{
int n1;int n2;
void Test45(){
n1=10;
n2=20;
}
void show(){
System.out.println("n1="+n1+"\t n2="+n2+"\t Sum="+(n1+n2));
}
public static void main(String args[]){
Test45 t1=new Test45();
t1.show();
t1.Test45();
t1.show();
System.out.println("Exit from main");
}
}