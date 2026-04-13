import java.util.Scanner;
public class Mvt{
public static void main(String[] args){
int totalMemory,noOfProcess;
int processSize;
Scanner sc=new Scanner(System.in);
System.out.print("Enter total memory available:");
totalMemory=sc.nextInt();
System.out.print("Enter no of Processes:");
noOfProcess=sc.nextInt();
for(int i=1;i<=noOfProcess;i++){
System.out.print("Enter memory required for process"+i+":");
processSize=sc.nextInt();
if(processSize<=totalMemory){
System.out.println("Process"+i+" is allocated memory");
totalMemory=totalMemory-processSize;
System.out.println("Remaining memory:"+totalMemory);
}
else
{
System.out.println("Process"+i+" cannot be allocated memory");
}
}
sc.close();
}
}
