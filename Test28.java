class Test28{
public static void main(String args[]){
int i=1;
for(i=1;i<=30;i++){
if(i%4==0 || i%5==0)
continue;
System.out.println(i);
}
}
}