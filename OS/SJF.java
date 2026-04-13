import java.util.*;
public class SJF
{
 public static void main(String[] args)
{
 Scanner sc=new Scanner(System.in);
 System.out.print("Enter number of processes:");
 int n=sc.nextInt();
 int[] bt=new int[n];
 int[] wt=new int[n];
 int[] tat=new int[n];
 int[] pid=new int[n];
 for(int i=0;i<n;i++){
  pid[i]=i+1;
  System.out.print("Enter Burst Time for P"+(i+1)+":");
  bt[i]=sc.nextInt();
 }
for(int i=0;i<n-1;i++){
 for(int j=i+1;j<n;j++){
  if(bt[i]>bt[j]){
   int temp=bt[i];
   bt[i]=bt[j];
   bt[j]=temp;
   temp=pid[i];
   pid[i]=pid[j];
   pid[j]=temp;
  }
 }
}
wt[0]=0;
for(int i=1;i<n;i++){
 wt[i]=wt[i-1]+bt[i-1];
}
double totalWT=0,totalTAT=0;
System.out.println("\nP\tBT\tWT\tTAT");
for(int i=0;i<n;i++){
 tat[i]=wt[i]+bt[i];
 totalWT +=wt[i];
 totalTAT +=tat[i];
 System.out.println("P"+pid[i]+"\t"+bt[i]+"\t"+wt[i]+"\t"+tat[i]);
}
System.out.println("\n Average WaitingTime:"+(totalWT/n));
System.out.println("\n Average Turnaround time:"+(totalTAT/n));
}
}