// package ARRAY.linearserach.java;

public class findmaxvalue {
  public static void main(String[] args) {
//       int []arr={-10,-8,-12,-4,-6,-23,-8,-24};
//       int max=Integer.MIN_VALUE;
//       for(int i=0;i<arr.length;i++){
//         // if(arr[i] > max)
//         //   max=arr[i];
//         max=Math.max(max,arr[i]);
//       }
//       System.out.println(" maximum value of gien array is:"+max);
//   }
// }



//find the minimun value of given array
  int []arr={-10,-8,-12,-4,-6,-23,-8,-24};
  int min=Integer.MAX_VALUE;
  for(int i=0;i<arr.length;i++){
    min=Math.min(min,arr[i]);
  }
  System.out.print(min);
}
}
