import java.util.*;
public class RotateArrayMaxDiff{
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
int K = 1;
int N = arr.length;
K = K%N;
int[] rotated = new int[N];
for (int i = 0; i<n; i++){
rotated[(i+K)%N] = arr[i];
}
int maxDiff = 0;
for (int i=0;i<n-1;i++){
int diff=Math.abs(rotated[i]-rotated[i+1]);
maxDiff=Math.max(maxDiff,diff);
}
System.out.println("Maximum Absolute Diffrence:"+maxDiff);
}
}