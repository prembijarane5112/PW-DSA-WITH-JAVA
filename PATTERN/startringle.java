import java.util.Scanner;

// public class startringle {
//   public static void main(String[] args) {
//   Scanner sc=new Scanner((System.in));
//   System.out.print("enter number:");
//   int m=sc.nextInt();
  
//   for(int i=1;i<=m;i++){
//     for(int j=1;j<=i;j++){
//       System.out.print("*"+" ");
//     }
//     System.out.println();
//   }
//   }
// }



// //print number
// public class startringle {
//   public static void main(String[] args) {
//   Scanner sc=new Scanner((System.in));
//   System.out.print("enter number:");
//   int m=sc.nextInt();
  
//   for(int i=1;i<=m;i++){
//     for(int j=1;j<=i;j++){
//       System.out.print(j+" ");
//     }
//     System.out.println();
//   }
//   }
// }



//howemeork print n=4   A 
// A B
// A B C

// public class startringle{
//   public static void main(String[] args) {
//       Scanner sc=new Scanner(System.in);
//       System.out.print("enter a number:");
//       int m=sc.nextInt();
//       for(int i=1;i<=m;i++){
//         for(int j=1;j<=i;j++){
//           System.out.print((char)(j+64) +" ");
//                 }
//                 System.out.println();
//       }
//   }
// }



//homework 2 print a number 
// 1 
// 2 2
// 3 3 3
// 4 4 4 4 

// public  class startringle{
//   public static void main(String[] args) {
//       Scanner sc=new Scanner(System.in);
//       System.out.print("enter a number");
//       int n=sc.nextInt();
//       for(int i=1;i<=n;i++){
//         for(int j=1;j<=i;j++){
//           System.out.print(i +" ");
//         }
//         System.out.println();
//       }
//   }
// }



// hw no 3- print n=5;
// 1 
// A B 
// 2 3 4
// A B C D


public class startringle{
  public static void main(String[] args) {
      Scanner sc=new Scanner(System.in);
      System.out.print("enter a number:");
      int n=sc.nextInt();
      for(int i=1;i<=n;i++){
      for(int j=1;j<=i;j++){
        if(i %2 !=0){
        System.out.print(i+ " ");
        }
    else if (i % 2==0){
      System.out.print((char)(j+64)+" ");
  }
   
}
System.out.println();
  }
}
}