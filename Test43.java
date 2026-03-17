import java.io.*;
class Test43{
int n;String str;
/*Test43(){
}*/
Test43(int num){
n=num; str="BCA";
}
Test43(String s){
n=100; str=s;
}
Test43(int num, String s){
n=num; str=s;
}
Test43(String s,int num){
n=num; str=s;
}
void show(){
System.out.println("n="+n+"\t str="+str);
}
public static void main(String args[]){
Test43 t1=new Test43();t1.show();
Test43 t2=new Test43("MCA");t2.show();
Test43 t3=new Test43(2);t3.show();
Test43 t4=new Test43(20,"MBA");t4.show();
Test43 t5=new Test43("MCOM",4);t5.show();
System.out.println("Exit from main");
}
}