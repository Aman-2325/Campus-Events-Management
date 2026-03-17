class Test23{
public static void main(String args[]){
boolean n=false;
do{
System.out.println(n);
n=!n;
}while(n);
n=!n;
while(n);{
System.out.println(n);
n=!n;
}
System.out.println(n);
}
}