import java.io.*;
class Test44{
int n1;int n2;
Test44(){
n1=10;
n2=20;
}
Test44(int num){
n1=num;
}
Test44(int num1, int num2){
n1=num1; n2=num2;
}
void show(){
System.out.println("n1="+n1+"\t n2="+n2+"\t Sum="+(n1+n2));
}
public static void main(String args[]){
Test44 t1=new Test44();
Test44 t2=new Test44(30);
Test44 t3=new Test44(200,500);
t1.show();t2.show();t3.show();
System.out.println("Exit from main");
}
}