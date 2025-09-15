// import java.util.*;
// public class starrectangle {
//   //enter row and column iby using a user input
//   public static void main(String args[]){
//     Scanner sc=new Scanner(System.in);
//     System.out.print("enter rows & coloumn:");
//     int m=sc.nextInt();
//     int n=sc.nextInt();
//     for(int i=0;i<m;i++){
//       for(int j=0;j<n;j++){
//         System.out.print("*"+ " ");
//       }
//       System.out.println();
//     }
//   }
// }



//for numberrectangle print 
// import java.util.*;
// public class starrectangle {
//   //enter row and column iby using a user input
//   public static void main(String args[]){
//     Scanner sc=new Scanner(System.in);
//     System.out.print("enter rows & coloumn:");
//     int m=sc.nextInt();
//     int n=sc.nextInt();
//     for(int i=0;i<m;i++){
//       for(int j=0;j<n;j++){
//         System.out.print(j+ " ");
//       }
//       System.out.println();
//     }
//   }
// }

//for chaacterrectangle only
// import java.util.*;
// public class starrectangle {
//   //enter row and column iby using a user input
//   public static void main(String args[]){
//     Scanner sc=new Scanner(System.in);
//     System.out.print("enter rows & coloumn:");
//     int m=sc.nextInt();
//     int n=sc.nextInt();
//     for(int i=0;i<m;i++){
//       for(int j=0;j<n;j++){
//         System.out.print((char)(j+65)+ " ");
//       }
//       System.out.println();
//     }
//   }
// }


//homework
// import java.util.*;
// class starrectangle{
//   public static void main(String[] args) {
//       Scanner sc=new Scanner(System.in);
//       System.out.print("enter row and col:");
// int m=sc.nextInt();
// int n=sc.nextInt();
// for(int i=1;i<=m;i++){
//   for(int j=1;j<=n;j++){
//     System.out.print((char)(i+64)+" ");
//   }
//   System.out.println();
// }
//   }
// }


// print charracterrectangle by small value a b c

import java.util.Scanner;

class starrectangle{
  public static void main(String[] args) {
      Scanner sc=new Scanner(System.in);
      System.out.print("enter row and col:");
      int m=sc.nextInt();
      int n=sc.nextInt();
      for(int i=1;i<=m;i++){
        for(int j=1;j<=n;j++){
          System.out.print((char)(j+96)+" ");
        }
        System.out.println();
      }
  }
}