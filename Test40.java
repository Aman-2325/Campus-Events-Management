import java.io.*;
class Test40{
Test40(){
System.out.println("Test40() called");
}
Test40(int num){
System.out.println("Test40(int) called");
}
Test40(String s){
System.out.println("Test40(String) called");
}
Test40(int num, String s){
System.out.println("Test40(int, String) called");
}
Test40(String s,int num){
System.out.println("Test40(String,int) called");
}
public static void main(String args[]){
Test40 t1=new Test40();
Test40 t2=new Test40("MCA");
Test40 t3=new Test40(2);
Test40 t4=new Test40(2,"MCA");
Test40 t5=new Test40("MCA",2);
System.out.println("Exit from main");
}
}
