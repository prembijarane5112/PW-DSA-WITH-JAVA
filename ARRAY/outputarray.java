package ARRAY;

// import java.util.Scanner;

// public class outputarray {
//   public static void main(String[] args) {
//       		int[] arr=new int[5];
// 		arr[0]=10;
// 		arr[1]=20;
// 		arr[2]=30;
// 		arr[3]=40;
// 		arr[4]=50;
//     for(int i=1;i<5;i++){
//       System.out.print(arr[i]+" ");
//     }
//   }
// }



//input of the array
import java.util.*;
public class outputarray {
  public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("enter array size:");
		int n=sc.nextInt();
      		int[] arr=new int[n];
		for(int i=0;i<=n-1;i++){
			arr[i]=sc.nextInt();
		}
					
					//print the op

    for(int i=0;i<=n-1;i++){
      System.out.print(arr[i]+ " ");
    }
  }
}

