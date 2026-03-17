import java.io.*;
class Test38{
Test38(){
System.out.println("Test38() called");
}
static void m2(){
System.out.println("m2() called");
}
void m1(){
m2();
System.out.println("m1() called");
}
public static void main(String args[]){
Test38 t1=new Test38();
m2();
t1.m1();
System.out.println("Exit from main");
}
}
