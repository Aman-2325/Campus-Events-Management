import java.io.*;
class Test47{
void show(){
System.out.println("show()");
}
void show(int n){
System.out.println("show(int)");
}
void show(String s){
System.out.println("show(string)");
}
void show(int n,String s){
System.out.println("show(int,string)");
}
void show(String s,int n){
System.out.println("show(string,int)");
}
public static void main(String args[]){
Test47 t1=new Test47();
t1.show("Hello",20);
t1.show("SMS");
System.out.println("Exit from main");
}
}