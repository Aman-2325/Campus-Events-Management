import java.io.*;
class Test39{
/*Test39(){
System.out.println("Test39() called");
}*/
static void m2(){
System.out.println("m2() called");
}
void m1(){
m2();
System.out.println("m1() called");
}
public static void main(String args[]){
Test39 t1=new Test39();
m2();
t1.m1();
System.out.println("Exit from main");
}
}
