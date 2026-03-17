import java.io.*;
class Test41{
int n;String str;
Test41(){
n=10; str="BCA";
}
Test41(int num){
n=num; str="BCA";
}
Test41(String s){
n=100; str=s;
}
Test41(int num, String s){
n=num; str=s;
}
Test41(String s,int num){
n=num; str=s;
}
public static void main(String args[]){
Test41 t1=new Test41();
Test41 t2=new Test41("MCA");
Test41 t3=new Test41(2);
Test41 t4=new Test41(20,"MBA");
Test41 t5=new Test41("MCOM",4);
System.out.println("Exit from main");
}
}
