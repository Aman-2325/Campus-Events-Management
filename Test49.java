import java.io.*;
class A{
void m1(){
System.out.println("m1() fro A");
}
void m2(){
System.out.println("m2() fro A");
}
}
class B extends A{
public static void main(String args[]){
B b1=new B();
b1.m1();
b1.m2();
System.out.println("Exit from main");
}
}