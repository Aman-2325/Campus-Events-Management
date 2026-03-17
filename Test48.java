import java.io.*;
class Test48{
void area(int s){
System.out.println("Area of SQ: "+s*s);
}
void area(int l,int b){
System.out.println(l*b)`;
}

public static void main(String args[]){
Test48 t1=new Test48();
t1.area(5);
t1.area(3,6);
System.out.println("Exit from main");
}
}