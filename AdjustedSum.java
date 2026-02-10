import java.util.*;
public class AdjustedSum{
public static void main(String[] args){
int sum = 0;
Scanner sc = new Scanner(System.in);
System.out.println("enter the size of array:");
int n=sc.nextInt();
int[] arr=new int[n];
System.out.println("enter the array values");
for(int i=0;i<n;i++){
arr[i]=sc.nextInt();
}
for (int i=0;i<n;i++){
if(arr[i]%2==0){
sum+=arr[i];
}else{
sum -=arr[i];
}
}
System.out.println("Final Adjusted Sum:"+sum);
}
}