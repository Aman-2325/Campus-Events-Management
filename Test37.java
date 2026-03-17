import java.io.*;
class Test37{
Test37(){
System.out.println("Test37() called");
}
void m1(){
System.out.println("m1() called");
}
public static void main(String args[]){
Test37 t1=new Test37();
t1.m1();
System.out.println("Exit from main");
}
}
