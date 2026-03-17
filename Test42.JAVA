import java.io.*;
class Test42{
int n;String str;
Test42(){
n=10; str="BCA";
}
Test42(int num){
n=num; str="BCA";
}
Test42(String s){
n=100; str=s;
}
Test42(int num, String s){
n=num; str=s;
}
Test42(String s,int num){
n=num; str=s;
}
void show(){
System.out.println("n="+n+"\t str="+str);
}
public static void main(String args[]){
Test42 t1=new Test42();
Test42 t2=new Test42("MCA");
Test42 t3=new Test42(2);
Test42 t4=new Test42(20,"MBA");
Test42 t5=new Test42("MCOM",4);
t1.show();t2.show();t3.show();t4.show();t5.show();
System.out.println("Exit from main");
}
}