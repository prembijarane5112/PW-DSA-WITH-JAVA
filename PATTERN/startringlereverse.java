import java.util.Scanner;

// public class startringlereverse {
//   public static void main(String[] args) {
//       Scanner sc=new Scanner(System.in);
//       System.out.print("enter a number:");
//       int n=sc.nextInt();
//       for(int i=1;i<=n;i++){
//         for( int j=1;j<=n-i+1;j++){
//           System.out.print("*" +" ");
//         } 
//         System.out.println();
//       }
//   }
// }




// public class startringlereverse {
//   public static void main(String[] args) {
//       Scanner sc=new Scanner(System.in);
//       System.out.print("enter a number:");
//       int n=sc.nextInt();
//       for(int i=1;i<=n;i++){
//         for( int j=1;j<=n-i+1;j++){
//           System.out.print(j +" ");
//         } 
//         System.out.println();
//       }
//   }
// }



// public class startringlereverse {
//   public static void main(String[] args) {
//       Scanner sc=new Scanner(System.in);
//       System.out.print("enter a number:");
//       int n=sc.nextInt();
//       for(int i=1;i<=n;i++){
//         for( int j=1;j<=n-i+1;j++){
//           System.out.print(i +" ");
//         } 
//         System.out.println();
//       }
//   }
// }




public class startringlereverse {
  public static void main(String[] args) {
      Scanner sc=new Scanner(System.in);
      System.out.print("enter a number:");
      int n=sc.nextInt();
      for(int i=1;i<=n;i++){
        for( int j=1;j<=n-i+1;j++){
          // System.out.print((char)(i+64)+" ");
          System.out.print((char)(j+64)+" ");
        } 
        System.out.println();
      }
  }
}
