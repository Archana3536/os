import java.util.Scanner;
import java.lang.Math;
class Dp{
static int tph,howhung,cho;
static int[] philname=new int[20],status=new int[20],hu=new,int[20];
public static void main(String args[]){
Scanner sc=new Scanner(System.int);
System.out.println("DINING PHILOSPHER PROBLEM");
Sytem.out.println(Enter the total no .of philosophers:");
tph=sc.nextInt();
for(int i=0;i<tph;i++){
philname[i]=i+1;
status[i]=1;
}
System.out.println("How many are hungry");
howhung=sc.nestint();
if(howhung==tph){
System.out.println("All are hungry....Dead lock Stage will occur");
System.out.println("Exiting");
}
else{
for(int i=0;i<howhung;i++){
System.out.println("enter philospher position"+(i+1)+" :"");
hu[i]=sc.nextInt();
status[hu[i]]=2;
}
do{
System.out.println("1.one can eat at a time");
System.out.println("2.two can eat at a time");
System.out.println("3.Exit");
System.out.println("enter your choice");
cho=sc.nextInt();
switch(cho){
case 1:
     one();
     break;
case 2:
     two();
     break;
case 3:
     System exit(0);
default:
     System.out.println("Invalid choice");
}
}while(true);
}
}
public static int one(){
int pos=0;
System.out.println("\n Allow one Philosopher to eat at any time");
for(int i=0;i<howhung;i++,pos++){
System.out.println("Pid granted to eat "+philname[hu[pos]]);
for(int x=pos;x<howhung;x++){
System.out.println("pis Waiting "+philname[hu[x]]+" is waiting");
}
}
return 0;
}
public static int two(){
int s=0,t,r;
System.out.println("Allow Two Philospher to eat at a same time");
for(int i=0;i<howhung;i++){
for(int j=i+1;j<howhung;j++){
if((Math.abs(hu[i]-hu[j])>=1) && (Math.abs(hu[i]-hu[j])!=4)){
System.out..print("Combination "+(s+1));
t=hu[i];
r=hu[i];
s++;
System.out.println("P is granted to eat "+philname[hu[i]]+" and p"+philname[hu[j]]+"is granted to eat");
for(int x=0;x<howhung;x++){
if(hu[x]!=t &&hu[x]!=r){
System.out.println("P is waiting"+philname[hu[x]]+" i");
}
}
}
}
}
return 0;
}
}

