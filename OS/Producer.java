import java.util.Scanner;
import java.util.concurrent.Semaphore;
public class Producer{
static final int SIZE=5;
static int[] buffer=new int[SIZE];
static int in=0,out=0;
static int item=1;
static Semaphore empty=new Semaphore(SIZE);
static Semaphore full=new Semaphore(0);
static Semaphore mutex=new Semaphore(1);
static void produce(){
try{
empty.acquire();
mutex.acquire();
buffer[in]=item;
System.out.println("Produced items:"+item);
item++;
in=(in+1)%SIZE;
mutex.release();
full.release();
}
catch(InterruptedException e){
e.printStackTrace();
}
}
static void consume(){
try{
full.acquire();
mutex.acquire();
int consumed=buffer[out];
System.out.println("Consumed item:"+consumed);
out=(out+1)%SIZE;
mutex.release();
empty.release();
}
catch(InterruptedException e)
{
      e.printStackTrace();
}
}
public static void main(String[] args){
Scanner sc=new Scanner(System.in);
int choice;
while(true){
System.out.println("\n.....Producer Consumer Menu.....");
System.out.println("1.Produce Item");
System.out.println("2.Consume Item");
System.out.println("3.Exit");
System.out.print("Enter your choice:");
choice=sc.nextInt();
switch(choice){
case 1:
    produce();
    break;
case 2:
    consume();
    break;
case 3:
     System.out.println("Exiting Program.....");
     System.exit(0);
default:
     System.out.println("Invalid choice!");
}
}
}
}









