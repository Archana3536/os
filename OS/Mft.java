import java.util.Scanner;
public class Mft{
public static void main(String[] args){
int totalMemory,blockSize,noOfBlocks,noOfProcess;
int processSize;
Scanner sc=new Scanner(System.in);
System.out.print("Enter total MemorySize:");
totalMemory=sc.nextInt();
System.out.println("Enter Block Size:");
blockSize=sc.nextInt();
noOfBlocks=totalMemory/blockSize;
System.out.println("Total no of blocks:"+noOfBlocks);
System.out.print("Enter no of processes:");
noOfProcess=sc.nextInt();
for(int i=1;i<noOfProcess;i++){
System.out.print("Enter memory requried for process"+i+":");
processSize=sc.nextInt();
if(processSize<=blockSize&&noOfBlocks>0){
System.out.println("Process"+i+ " is allocated memory");
noOfBlocks--;
}
else
{
System.out.println("Process"+i+ " cannot be allocated memory");
}
}
sc.close();
}
}
